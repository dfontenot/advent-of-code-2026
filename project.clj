(defproject advent-of-code-2026 "0.1.0-SNAPSHOT"
  :description "Advent of Code 2026 solutions"
  :url "https://example.com/FIXME"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.2"]]
  :main ^:skip-aot advent-of-code-2026.core
  :target-path "target/%s"
  ; source: https://stackoverflow.com/a/39211447
  :profiles {:day1 {:main advent-of-code-2026.day1}
             :day2 {:main advent-of-code-2026.day2} :uberjar {:aot :all
                                                              :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})
