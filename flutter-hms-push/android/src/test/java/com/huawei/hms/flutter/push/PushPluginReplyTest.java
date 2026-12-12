package com.huawei.hms.flutter.push;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;

import com.huawei.hms.flutter.push.hms.FlutterHmsInstanceId;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel.Result;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

import java.lang.reflect.Field;
import java.util.Collections;

/**
 * Estrelio fork: each method call that Dart awaits must reply, or its Future never completes.
 * Push.disableLogger() without a reply kept an app that awaits it at startup on its splash screen.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35)
public class PushPluginReplyTest {

    @Test
    public void disableLogger_repliesWithSuccess() throws Exception {
        assertRepliesWithSuccessOnce(new MethodCall("disableLogger", null));
    }

    @Test
    public void enableLogger_repliesWithSuccess() throws Exception {
        assertRepliesWithSuccessOnce(new MethodCall("enableLogger", null));
    }

    @Test
    public void showToast_repliesWithSuccess() throws Exception {
        assertRepliesWithSuccessOnce(new MethodCall("showToast", Collections.singletonMap("msg", "Hello")));
    }

    @Test
    public void getMultiSenderToken_repliesWithSuccess() throws Exception {
        assertRepliesWithSuccessOnce(new MethodCall("getMultiSenderToken", Collections.singletonMap("subjectId", "subject")));
    }

    private static void assertRepliesWithSuccessOnce(MethodCall call) throws Exception {
        PushPlugin plugin = new PushPlugin();
        setField(plugin, "context", ApplicationProvider.getApplicationContext());
        setField(plugin, "hmsInstanceId", mock(FlutterHmsInstanceId.class));
        Result result = mock(Result.class);

        plugin.onMethodCall(call, result);

        verify(result).success(null);
        verifyNoMoreInteractions(result);
    }

    private static void setField(PushPlugin plugin, String name, Object value) throws Exception {
        Field field = PushPlugin.class.getDeclaredField(name);
        field.setAccessible(true);
        field.set(plugin, value);
    }
}
