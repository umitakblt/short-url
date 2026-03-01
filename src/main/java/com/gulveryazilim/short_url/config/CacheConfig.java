package com.gulveryazilim.short_url.config;

import com.hazelcast.config.*;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@EnableCaching
@Configuration
public class CacheConfig {
    private static Logger log = LoggerFactory.getLogger(CacheConfig.class);

    @Bean
    public CacheManager cacheManager(HazelcastInstance hazelcastInstance) {
        log.debug("Starting HazelcastCacheManager");
        return new com.hazelcast.spring.cache.HazelcastCacheManager(hazelcastInstance);
    }

    @Bean(value = "hazelcastInstance")
    public HazelcastInstance hazelcastInstance(AppConfiguration appConfiguration) {
        log.debug("Configuring Hazelcast");
        HazelcastInstance hazelCastInstance = Hazelcast.getHazelcastInstanceByName("digitalInsuranceShortUrlHazelcast");
        if (hazelCastInstance != null) {
            log.debug("Hazelcast already initialized");
            return hazelCastInstance;
        }
        AppConfiguration.HazelcastProperties hazelcastProperties = appConfiguration.getHazelcast();
        Config config = new Config();
        config.setInstanceName(hazelcastProperties.getHazelcastInstanceName());
        config.getNetworkConfig().setPort(hazelcastProperties.getPort());
        config.getNetworkConfig().setPortAutoIncrement(true);
        config.getNetworkConfig().getJoin().getAwsConfig().setEnabled(hazelcastProperties.isAwsConfigEnabled());

        if (hazelcastProperties.isTcpConfigEnabled()) {
            config.getNetworkConfig().getJoin().getTcpIpConfig().setEnabled(hazelcastProperties.isTcpConfigEnabled());
            config.getJetConfig().setEnabled(true);
            if (!hazelcastProperties.getTcpIpMembers().isEmpty()) {
                config.getNetworkConfig().getJoin().getTcpIpConfig().setMembers(hazelcastProperties.getTcpIpMembers());
            }
        }

        config.getNetworkConfig().getJoin().getMulticastConfig().setEnabled(hazelcastProperties.isMulticastConfigEnabled());

        if (hazelcastProperties.isKubernetesConfigEnabled()) {
            config.getNetworkConfig().getJoin().getKubernetesConfig().setEnabled(hazelcastProperties.isKubernetesConfigEnabled());

            if (hazelcastProperties.getKubernetesNamespace() != null && !hazelcastProperties.getKubernetesNamespace().isEmpty()) {
                config.getNetworkConfig().getJoin().getKubernetesConfig().setProperty("namespace", hazelcastProperties.getKubernetesNamespace());
            }

            if (hazelcastProperties.getKubernetesServiceName() != null && !hazelcastProperties.getKubernetesServiceName().isEmpty()) {
                config.getNetworkConfig().getJoin().getKubernetesConfig().setProperty("service-name", hazelcastProperties.getKubernetesServiceName());
            }

            if (hazelcastProperties.getKubernetesServiceDnsName() != null && !hazelcastProperties.getKubernetesServiceDnsName().isEmpty()) {
                config.getNetworkConfig().getJoin().getKubernetesConfig().setProperty("service-dns", hazelcastProperties.getKubernetesServiceDnsName());
            }
        }

        config.setManagementCenterConfig(new ManagementCenterConfig());
        config.addMapConfig(initializeDefaultMapConfig(hazelcastProperties));
        config.addMapConfig(initializeDomainMapConfig(hazelcastProperties));
        return Hazelcast.newHazelcastInstance(config);
    }

    private MapConfig initializeDomainMapConfig(AppConfiguration.HazelcastProperties hazelcastProperties) {
        MapConfig mapConfig = new MapConfig("com.fibabanka.short_url.*");
        mapConfig.setBackupCount(hazelcastProperties.getBackupCount());
        mapConfig.getEvictionConfig().setEvictionPolicy(EvictionPolicy.LRU);
        mapConfig.getEvictionConfig().setMaxSizePolicy(MaxSizePolicy.USED_HEAP_SIZE);
        mapConfig.setTimeToLiveSeconds(hazelcastProperties.getTimeToLiveSecond());
        return mapConfig;

    }

    private MapConfig initializeDefaultMapConfig(AppConfiguration.HazelcastProperties hazelcastProperties) {
        MapConfig mapConfig = new MapConfig("default");
        mapConfig.setBackupCount(hazelcastProperties.getBackupCount());
        mapConfig.getEvictionConfig().setEvictionPolicy(EvictionPolicy.LRU);
        mapConfig.getEvictionConfig().setMaxSizePolicy(MaxSizePolicy.USED_HEAP_SIZE);
        mapConfig.setTimeToLiveSeconds(hazelcastProperties.getTimeToLiveSecond());
        return mapConfig;
    }

    @PreDestroy
    public void destroy() {
        log.info("Closing Cache Manager");
        Hazelcast.shutdownAll();
    }

}
