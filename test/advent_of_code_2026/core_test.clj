(ns advent-of-code-2026.core-test
  (:require [clojure.test :refer :all]
            [advent-of-code-2026.core :refer :all]))

(deftest line-reducer-test
  (testing "line-reducer callback"
    (is (= (reduce line-reducer (hash-map) ["1" "2" "1" "3"]) {1 2, 2 1, 3, 1}))))
