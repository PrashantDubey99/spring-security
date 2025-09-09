package com.pd.spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

@Service
public class CacheInspectionService {
    @Autowired
    private CacheManager cacheManager;

    public void printCacheContents(String cacheName) {
        Cache cache = cacheManager.getCache(cacheName);
        if(cache != null) {
            System.out.println("Cache " + cacheName + " is empty---"+cache.getNativeCache().toString());
        }else{
            System.out.println("Cache " + cacheName + " is not empty");
        }
    }
}
