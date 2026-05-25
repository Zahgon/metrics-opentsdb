package com.github.sps.metrics;

import java.util.Map;
import java.util.regex.Pattern;
import com.codahale.metrics.Gauge;
import com.codahale.metrics.Metric;
import com.codahale.metrics.MetricRegistry;
import com.codahale.metrics.Reservoir;
import com.codahale.metrics.Timer;

public class TaggedMetricRegistry extends MetricRegistry {

    public static final String delimiter = "~";

    private final Timer timeToFindMetric;

    private final Gauge<Integer> metricsCount;

    public TaggedMetricRegistry() {
        super();
        timeToFindMetric = this.timer("tagged-metric-registry-time-to-find-metric");
        metricsCount = new Gauge<Integer>() {

            @Override
            public Integer getValue() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        register("metrics-count", metricsCount);
    }

    public TaggedMetric getOrRegisterTaggedMetric(final String name, final TaggedMetric metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedCounter taggedCounter(final String name, final Map<String, String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedCounter getTaggedCounter(final String name, final Map<String, String> searchTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedMeter taggedMeter(final String name, final Map<String, String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedMeter getTaggedMeter(final String name, final Map<String, String> searchTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedHistogram taggedHistogram(final Reservoir reservoir, final String name, final Map<String, String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedHistogram getTaggedHistogram(final String name, final Map<String, String> searchTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedTimer taggedTimer(final String name, final Map<String, String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedTimer getTaggedTimer(final String name, final Map<String, String> searchTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TaggedMetric getTaggedMetric(final String name, final Map<String, String> searchTags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getTaggedName(final String name, final Map<String, String> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getBaseName(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
