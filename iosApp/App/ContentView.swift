import SharedKit
import SwiftUI

struct ContentView: View {
    private let bootstrap = SharedBootstrap()

    var body: some View {
        let boundary = bootstrap.moduleBoundary()

        NavigationStack {
            List {
                Section("Shared core") {
                    Text(bootstrap.platformSummary())
                    Text(bootstrap.audioStatus())
                }

                Section("Responsibility boundaries") {
                    LabeledContent("shared", value: boundary.shared)
                    LabeledContent("android", value: boundary.android)
                    LabeledContent("ios", value: boundary.ios)
                }
            }
            .navigationTitle(bootstrap.appName())
        }
    }
}
