package oops

import java.io.File
import javax.sql.DataSource












sealed class error(val Message:String){
    class NetworkError :error("Network failure")
    class DatabaseError :error("Database Cannot be Reached")
    class UnknownError :error("An Unknown Error has Occured")
}



enum class ErrorServerity{MAJOR,MINOR,CRITICAL}

sealed class Error (val serverity: ErrorServerity){
    class FileReadError(val file:File):Error(ErrorServerity.MAJOR)
    class DatabaseError(var  source : DataSource):Error(ErrorServerity.CRITICAL)
    object RuntimeError :Error(ErrorServerity.MINOR)

}





fun main(){


//    val errorlist= listOf(error.DatabaseError(),error.NetworkError(),error.UnknownError())
//    errorlist.forEach{ println(it.Message) }



}