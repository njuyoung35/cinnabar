(ns cinnabar.core
  "Small, deliberately framework-free entry point for Cinnabar.")

(defn describe []
  {:project/name "Cinnabar"
   :project/intent :design-data-workbench
   :project/status :experimental})

(defn -main [& _args]
  (prn (describe)))
