(ns io.djy.try-datastar.main
  (:require
    [compojure.core                               :refer [defroutes GET]]
    [compojure.route                              :as    route]
    [io.djy.try-datastar.layout                   :as    layout]
    [ring.adapter.jetty                           :refer [run-jetty]]
    [ring.middleware.content-type                 :refer [wrap-content-type]]
    [ring.middleware.resource                     :refer [wrap-resource]]
    [starfederation.datastar.clojure.api          :as    d*]
    [starfederation.datastar.clojure.adapter.ring :as    d*.gen]))

(defn- hal-div
  [text]
  (layout/html [:div {:id "hal"} text]))

(defn- endpoint
  [req]
  (d*.gen/->sse-response
    req
    {d*.gen/on-open
     (fn [x]
       (d*/patch-elements!
         x
         (hal-div "I'm sorry, Dave. I'm afraid I can't do that."))
       (Thread/sleep 1000)
       (d*/patch-elements! x (hal-div "Waiting for an order..."))
       (d*/close-sse! x))}))

(defn- hello-world
  []
  (layout/page
    [:h1 "Hello world"]
    [:button
     {"data-on:click" "@get('/endpoint')"}
     "Open the pod bay doors, HAL."]
    [:div
     {:id "hal"}
     "Waiting for an order..."]))

(defroutes app
  (GET "/" _req (hello-world))
  (GET "/endpoint" req (endpoint req))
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
