package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A143626 Decimal expansion of the constant E_3(1) := Sum_{k &gt;= 0} (-1)^floor(k/3)*k/k! = 1/1! + 2/2! - 3/3! - 4/4! - 5/5! + + + - - - ...  .
 * @author Gregory Morse
 */
public class A143626 extends RapidRationalSum {

  /** Construct the sequence. */
  public A143626() {
    super(1, 1, 2, k -> new Q((k / 3 & 1) == 0 ? k : -k, Functions.FACTORIAL.z(k)));
  }
}
