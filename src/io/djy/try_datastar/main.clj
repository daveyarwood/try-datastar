(ns io.djy.try-datastar.main
  (:require
    [compojure.core               :refer [defroutes GET]]
    [compojure.route              :as    route]
    [io.djy.try-datastar.layout   :as    layout]
    [ring.adapter.jetty           :refer [run-jetty]]
    [ring.middleware.content-type :refer [wrap-content-type]]
    [ring.middleware.resource     :refer [wrap-resource]]))

(defn- endpoint
  []
  (layout/html
    [:div
     {:id "hal"}
     "I'm sorry, Dave. I'm afraid I can't do that."]))

(defn- hello-world
  []
  (layout/page
    [:h1 "Hello world"]
    [:button
     {"data-on:click" "@get('/endpoint')"}
     "Open the pod bay doors, HAL."]
    [:div {:id "hal"}]))

(defroutes app
  (GET "/" _req (hello-world))
  (GET "/endpoint" _req (endpoint))
  (route/not-found "Page not found"))

(def handler
  (-> app
      (wrap-resource "public")
      (wrap-content-type)))

(defn -main
  [& [port]]
  (run-jetty
    handler
    {:port (if port (Integer/parseInt port) 3000)}))
