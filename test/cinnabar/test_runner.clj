(ns cinnabar.test-runner
  (:require [clojure.test :as t]
            [cinnabar.core-test]))

(defn -main [& _args]
  (let [{:keys [fail error]} (t/run-tests 'cinnabar.core-test)]
    (when (pos? (+ fail error))
      (System/exit 1))))
