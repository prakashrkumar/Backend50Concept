package com.backendConcept.BackendConcept.config;

import java.util.StringJoiner;

import org.springframework.stereotype.Component;

@Component
public class KeyGenerator {

    private static final String SCROLL_CACHE_PREFIX = "products:scroll";
    // products:scroll:search=laptop:live=true:minPrice=100.0:sortBy=price:sortDir=ASC:scrollId=abc123:pageSize=10

    // create Key
    public String generateScrollCacheKey(
            String search,
            Boolean live,
            Boolean outOfStock,
            Double minPrice,
            Double maxPrice,
            String scrollId,
            int pageSize,
            String sortBy,
            String sortDirection
    ) {
        StringJoiner joiner = new StringJoiner(":");
        joiner.add(SCROLL_CACHE_PREFIX);
        addIfNotNull(joiner, "search", search);
        addIfNotNull(joiner, "live", live);
        addIfNotNull(joiner, "outOfStock", outOfStock);
        addIfNotNull(joiner, "minPrice", minPrice);
        addIfNotNull(joiner, "maxPrice", maxPrice);

//        addIfNotNull(joiner, "pageSize", pageSize);
//        addIfNotNull(joiner, "sortBy", sortBy);
//        addIfNotNull(joiner, "sortDirection", sortDirection);

        joiner.add("pageSize=" + pageSize);
        joiner.add("sortBy=" + sortBy);
        joiner.add("sortDirection=" + sortDirection);
        System.out.println(joiner.toString());

        // convert stringjoiner to final string
        return joiner.toString();
    }

    public String generateScrollCachePattern() {
        return SCROLL_CACHE_PREFIX + ":*";
    }

    private void addIfNotNull(StringJoiner joiner, String key, Object value) {
        if (value != null) {
            joiner.add(key + "=" + value);
        }
    }
}
