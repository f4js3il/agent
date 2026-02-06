package com.example.agent;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ResourceResolutionTest {

    @Autowired
    private ResourcePatternResolver resourcePatternResolver;

    @Test
    void testResolveAgents() throws IOException {
        Resource[] resources = resourcePatternResolver.getResources("classpath:/agents");
        System.out.println("[DEBUG_LOG] Resources found for 'classpath:/agents': " + resources.length);
        for (Resource r : resources) {
            System.out.println("[DEBUG_LOG] Resource: " + r.getDescription() + " exists: " + r.exists());
            // If it exists, try to open it
            if (r.exists() && r.isFile()) {
                 try {
                     r.getInputStream().close();
                     System.out.println("[DEBUG_LOG] Successfully opened: " + r.getFilename());
                 } catch (IOException e) {
                     System.out.println("[DEBUG_LOG] Failed to open: " + r.getFilename() + " - " + e.getMessage());
                     throw e;
                 }
            }
        }

        resources = resourcePatternResolver.getResources("classpath:/agents/*");
        System.out.println("[DEBUG_LOG] Resources found for 'classpath:/agents/*': " + resources.length);
        for (Resource r : resources) {
            System.out.println("[DEBUG_LOG] Resource: " + r.getDescription() + " exists: " + r.exists());
            try {
                r.getInputStream().close();
                System.out.println("[DEBUG_LOG] Successfully opened: " + r.getFilename());
            } catch (IOException e) {
                System.out.println("[DEBUG_LOG] Failed to open: " + r.getFilename() + " - " + e.getMessage());
                throw e;
            }
        }
    }
}
