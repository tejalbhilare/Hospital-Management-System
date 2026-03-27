data class Patient(var id:Int,var name:String,var admitted:Boolean=false,var ward:String?=null,var doc:Int?=null)
data class Doctor(var id:Int,var name:String)
data class Appointment(var id:Int,var pid:Int,var did:Int,var date:String)

class Hospital {
    private val patients=mutableListOf<Patient>()
    private val doctors=mutableListOf<Doctor>()
    private val appts=mutableListOf<Appointment>()
    private var pid=1001
    private var did=501
    private var aid=1

    fun addDoctor(name:String){
        doctors.add(Doctor(did++,name))
        println("Doctor added")
    }

    fun addPatient(name:String){
        patients.add(Patient(pid++,name))
        println("Patient added")
    }

    fun admit(p:Int,d:Int,w:String){
        val pat=patients.find{it.id==p}
        val doc=doctors.find{it.id==d}

        if(pat!=null && doc!=null){
            pat.admitted=true
            pat.ward=w
            pat.doc=d
            println("${pat.name} admitted in $w")
        } else {
            println("Invalid Patient or Doctor ID")
        }
    }

    fun discharge(p:Int){
        val pat=patients.find{it.id==p}
        if(pat!=null && pat.admitted){
            pat.admitted=false
            pat.ward=null
            pat.doc=null
            println("Patient discharged")
        } else {
            println("Invalid ID or not admitted")
        }
    }

    fun book(p:Int,d:Int,date:String){
        val pat=patients.find{it.id==p}
        val doc=doctors.find{it.id==d}

        if(pat!=null && doc!=null){
            appts.add(Appointment(aid++,p,d,date))
            println("Appointment booked")
        } else {
            println("Invalid Patient or Doctor ID")
        }
    }

    fun show(){
        println("\nDoctors:")
        doctors.forEach{println("${it.id} - ${it.name}")}

        println("\nPatients:")
        patients.forEach{
            println("${it.id} - ${it.name} (${if(it.admitted) "Admitted" else "Out"})")
        }

        println("\nAppointments:")
        appts.forEach{
            println("${it.id} - Patient:${it.pid} Doctor:${it.did} Date:${it.date}")
        }
    }
}

fun main(){
    val h=Hospital()

    while(true){
        println("\n1.Add Doctor 2.Add Patient 3.Admit 4.Discharge 5.Book 6.Show 7.Exit")
        print("Enter choice: ")

        val ch = readLine()?.toIntOrNull() ?: continue

        when(ch){
            1->{
                print("Enter Doctor Name: ")
                val name=readLine() ?: ""
                h.addDoctor(name)
            }

            2->{
                print("Enter Patient Name: ")
                val name=readLine() ?: ""
                h.addPatient(name)
            }

            3->{
                print("Enter Patient ID: ")
                val p=readLine()?.toIntOrNull() ?: continue

                print("Enter Doctor ID: ")
                val d=readLine()?.toIntOrNull() ?: continue

                print("Enter Ward: ")
                val w=readLine() ?: ""

                h.admit(p,d,w)
            }

            4->{
                print("Enter Patient ID: ")
                val p=readLine()?.toIntOrNull() ?: continue
                h.discharge(p)
            }

            5->{
                print("Enter Patient ID: ")
                val p=readLine()?.toIntOrNull() ?: continue

                print("Enter Doctor ID: ")
                val d=readLine()?.toIntOrNull() ?: continue

                print("Enter Date (YYYY-MM-DD): ")
                val date=readLine() ?: ""

                h.book(p,d,date)
            }

            6-> h.show()

            7->{
                println("Exiting... Thank you!")
                return
            }

            else-> println("Invalid choice")
        }
    }
}