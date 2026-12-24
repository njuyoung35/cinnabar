(ns cinnabar.core-test
  (:require [clojure.test :refer [deftest is testing]]
            [cinnabar.core :as cinnabar]))

(deftest initial-description-test
  (testing "the initial entry point exposes a stable, inspectable value"
    (is (= "Cinnabar" (:project/name (cinnabar/describe))))
    (is (= :design-data-workbench
           (:project/intent (cinnabar/describe))))))
