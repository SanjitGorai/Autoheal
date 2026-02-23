package util;

import static com.autoheal.config.ReportingConfig.enabledWithDefaults;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import com.autoheal.AutoHealLocator;
import com.autoheal.config.AIConfig;
import com.autoheal.config.AutoHealConfiguration;
import com.autoheal.config.CacheConfig;
import com.autoheal.config.PerformanceConfig;
import com.autoheal.config.ReportingConfig;
import com.autoheal.model.AIProvider;

public class AutoHealManager {

    public static AutoHealLocator createMinimalAutoHeal(WebDriver driver) {
        AutoHealConfiguration config = AutoHealConfiguration.builder()
                .ai(AIConfig.builder()
                        .provider(AIProvider.GOOGLE_GEMINI)
                        .apiKey("AIzaSyA8RuLjlQGMaS17gBkCoie-IWZCQnRGAWw")
                        .timeout(Duration.ofSeconds(60))
                        .maxRetries(3)
                        .build())
                .cache(CacheConfig.builder()
                        .cacheType(CacheConfig.CacheType.PERSISTENT_FILE)
                        .maximumSize(10000)
                        .expireAfterWrite(Duration.ofHours(24))
                        .expireAfterAccess(Duration.ofHours(2))
                        .recordStats(true)
                        .build())
                .performance(PerformanceConfig.builder()
                        .elementTimeout(Duration.ofSeconds(60))
                        .threadPoolSize(4)
                        .enableMetrics(true)
                        .build())
               .reporting(enabledWithDefaults())
               .build();
               
           
        return AutoHealLocator.builder()
                .withWebAdapter(new com.autoheal.impl.adapter.SeleniumWebAutomationAdapter(driver))
                .withConfiguration(config)
                .build(); 
        
     /*       .reporting(ReportingConfig.builder()
                .enabled(true)                     
                .outputDirectory("C:/test-reports/autoheal") 
                .build()) */
        
       }
}
