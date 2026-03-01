package com.gulveryazilim.short_url.config;

import com.hazelcast.spi.properties.HazelcastProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "digital-insurance")
public class AppConfiguration {

    private HazelcastProperties hazelcast = new HazelcastProperties();

    public static class HazelcastProperties {
        private String hazelcastInstanceName;
        private int timeToLiveSecond = 60;
        private int backupCount = 1;
        private boolean awsConfigEnabled = false;
        private boolean tcpConfigEnabled = false;
        private List<String> tcpIpMembers = new ArrayList<>();
        private boolean multicastConfigEnabled = false;
        private boolean kubernetesConfigEnabled = false;
        private String kubernetesNamespace;
        private String kubernetesServiceName;
        private String kubernetesServiceDnsName;
        private int port = 5701;

        public HazelcastProperties() {}
        public String getHazelcastInstanceName() {return hazelcastInstanceName;}
        public void setHazelcastInstanceName(String hazelcastInstanceName) {this.hazelcastInstanceName = hazelcastInstanceName;}
        public int getTimeToLiveSecond() {return timeToLiveSecond;}
        public void setTimeToLiveSecond(int timeToLiveSecond) {
            this.timeToLiveSecond = timeToLiveSecond;
        }
        public int getBackupCount() {return backupCount;}
        public void setBackupCount(int backupCount) {
            this.backupCount = backupCount;
        }
        public boolean isAwsConfigEnabled() {return awsConfigEnabled;}
        public void setAwsConfigEnabled(boolean awsConfigEnabled) {
            this.awsConfigEnabled = awsConfigEnabled;
        }
        public boolean isTcpConfigEnabled() {return tcpConfigEnabled;}
        public void setTcpConfigEnabled(boolean tcpConfigEnabled) {
            this.tcpConfigEnabled = tcpConfigEnabled;
        }
        public List<String> getTcpIpMembers() {return tcpIpMembers;}
        public void setTcpIpMembers(List<String> tcpIpMembers) {
            this.tcpIpMembers = tcpIpMembers;
        }
        public boolean isMulticastConfigEnabled() {return multicastConfigEnabled;}
        public void setMulticastConfigEnabled(boolean multicastConfigEnabled) {
            this.multicastConfigEnabled = multicastConfigEnabled;
        }
        public boolean isKubernetesConfigEnabled() {return kubernetesConfigEnabled;}
        public void setKubernetesConfigEnabled(boolean kubernetesConfigEnabled) {
            this.kubernetesConfigEnabled = kubernetesConfigEnabled;
        }
        public String getKubernetesNamespace() {return kubernetesNamespace;}
        public void setKubernetesNamespace(String kubernetesNamespace) {
            this.kubernetesNamespace = kubernetesNamespace;
        }
        public String getKubernetesServiceName() {return kubernetesServiceName;}
        public void setKubernetesServiceName(String kubernetesServiceName) {
            this.kubernetesServiceName = kubernetesServiceName;
        }
        public String getKubernetesServiceDnsName() {return kubernetesServiceDnsName;}
        public void setKubernetesServiceDnsName(String kubernetesServiceDnsName) {
            this.kubernetesServiceDnsName = kubernetesServiceDnsName;
        }
        public int getPort() {return port;}
        public void setPort(int port) {this.port = port;}
    }

    public HazelcastProperties getHazelcast() {
        return hazelcast;
    }
    public void setHazelcast(HazelcastProperties hazelcast) {
        this.hazelcast = hazelcast;
    }
}
