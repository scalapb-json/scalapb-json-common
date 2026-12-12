package scalapb_json

import com.google.protobuf.struct.{ListValue, NullValue, Struct, Value}
import com.google.protobuf.wrappers.StringValue
import org.scalatest.Assertions._
import scalapb_json.ProtoMacros.*
import scalapb_json.ProtoMacrosJava._

object ProtoMacrosTest {

  def main(args: Array[String]): Unit = {
    assert(StringValue.fromJsonConstant("abc") == StringValue("abc"))

    val result = com.google.protobuf.struct.Struct.fromTextFormat(
      """fields {
        key: "a"
        value {
          list_value {
            values {
              number_value: 1.0
            }
            values {
              bool_value: false
            }
            values {
              null_value: NULL_VALUE
            }
            values {
              string_value: "x"
            }
          }
        }
      }"""
    )
    assert(
      result == Struct(
        Map(
          "a" -> Value(
            Value.Kind.ListValue(
              ListValue(
                List(
                  Value(Value.Kind.NumberValue(1.0)),
                  Value(Value.Kind.BoolValue(false)),
                  Value(Value.Kind.NullValue(NullValue.NULL_VALUE)),
                  Value(Value.Kind.StringValue("x"))
                )
              )
            )
          )
        )
      )
    )
  }
}
