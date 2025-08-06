import jenkins.model.*
import hudson.model.*
import java.util.concurrent.TimeUnit

// Adjust this threshold as needed (in hours)
def thresholdHours = 1
def thresholdMillis = TimeUnit.HOURS.toMillis(thresholdHours)
def now = System.currentTimeMillis()

println "🔍 Scanning for builds running longer than ${thresholdHours} hour(s)...\n"

def found = false

Jenkins.instance.getAllItems(Job).each { job ->
    job.builds.findAll { it.isBuilding() }.each { build ->
        def duration = now - build.getStartTimeInMillis()
        if (duration > thresholdMillis) {
            found = true
            def hours = duration / 1000 / 3600
            println "⚠️ ${build.getFullDisplayName()} -> ${build.getAbsoluteUrl()}"
            println "   Started: ${new Date(build.getStartTimeInMillis())}"
            println "   Duration: ${String.format('%.2f', hours)} hour(s)\n"
        }
    }
}

if (!found) {
    println "✨ No hanging builds detected over ${thresholdHours} hour(s)."
}