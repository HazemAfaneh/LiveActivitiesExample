import Foundation
import KMPLiveActivities
import Shared

@available(iOS 16.2, *)
final class LiveActivityKitBridge: LiveActivityBridge {

    init() {
        let controller = KMPLiveActivityController.shared
        controller.onStartResult = { activityId, success, errorKind in
            LiveActivityManager.shared.notifyStartResult(
                activityId: activityId,
                success: success,
                errorKind: errorKind
            )
        }
        controller.onPushToken = { activityId, token in
            LiveActivityManager.shared.notifyPushToken(activityId: activityId, token: token)
        }
        controller.onStatusChanged = { activityId, status in
            LiveActivityManager.shared.notifyStatusChanged(activityId: activityId, status: status)
        }
        controller.onStateChanged = { activityId, json in
            LiveActivityManager.shared.notifyStateChanged(activityId: activityId, contentStateJson: json)
        }
        controller.onActivitiesEnabledChanged = { enabled in
            LiveActivityManager.shared.notifyActivitiesEnabledChanged(enabled: enabled)
        }
        controller.onPushToStartToken = { token in
            LiveActivityManager.shared.notifyPushToStartToken(token: token)
        }
        controller.onActivitiesChanged = {
            LiveActivityManager.shared.notifyActivitiesChanged()
        }
    }

    func areActivitiesEnabled() -> Bool {
        KMPLiveActivityController.shared.areActivitiesEnabled
    }

    func start(
        activityId: String,
        key: String?,
        attributesTypeName: String,
        attributesJson: String,
        contentStateJson: String,
        staleAfterSeconds: Double,
        requestPushToken: Bool
    ) {
        KMPLiveActivityController.shared.start(
            activityId: activityId,
            key: key,
            attributesTypeName: attributesTypeName,
            attributesJson: attributesJson,
            contentStateJson: contentStateJson,
            staleAfterSeconds: staleAfterSeconds,
            requestPushToken: requestPushToken
        )
    }

    func update(activityId: String, contentStateJson: String, staleAfterSeconds: Double) {
        KMPLiveActivityController.shared.update(
            activityId: activityId,
            contentStateJson: contentStateJson,
            staleAfterSeconds: staleAfterSeconds
        )
    }

    func end(activityId: String, finalContentStateJson: String?, dismissalSeconds: Double) {
        KMPLiveActivityController.shared.end(
            activityId: activityId,
            finalContentStateJson: finalContentStateJson,
            dismissalSeconds: dismissalSeconds
        )
    }

    func restoreActivities() -> String {
        KMPLiveActivityController.shared.restoreActivities()
    }
}
