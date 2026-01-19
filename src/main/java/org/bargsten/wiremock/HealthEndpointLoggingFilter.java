package org.bargsten.wiremock;

import com.github.tomakehurst.wiremock.common.LocalNotifier;
import com.github.tomakehurst.wiremock.common.Notifier;
import com.github.tomakehurst.wiremock.extension.requestfilter.AdminRequestFilterV2;
import com.github.tomakehurst.wiremock.extension.requestfilter.RequestFilterAction;
import com.github.tomakehurst.wiremock.http.Request;
import com.github.tomakehurst.wiremock.stubbing.ServeEvent;

public class HealthEndpointLoggingFilter implements AdminRequestFilterV2 {

    private static final Notifier NULL_NOTIFIER = new Notifier() {
        @Override public void info(String message) {}
        @Override public void error(String message) {}
        @Override public void error(String message, Throwable t) {}
    };

    @Override
    public RequestFilterAction filter(Request request, ServeEvent serveEvent) {
        if (request.getUrl().equals("/health")) {
            LocalNotifier.set(NULL_NOTIFIER);
        }
        return RequestFilterAction.continueWith(request);
    }

    @Override
    public String getName() {
        return "health-endpoint-logging-filter";
    }
}
