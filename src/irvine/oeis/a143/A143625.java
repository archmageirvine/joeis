package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A143625 Decimal expansion of the constant E_3(0) := Sum_{n &gt;= 0} (-1)^floor(n/3)/n! = 1 + 1/1! + 1/2! - 1/3! - 1/4! - 1/5! + + + - - - ...  .
 * @author Gregory Morse
 */
public class A143625 extends RapidRationalSum {

  /** Construct the sequence. */
  public A143625() {
    super(1, 0, 1, k -> new Q((k / 3 & 1) == 0 ? 1 : -1, Functions.FACTORIAL.z(k)));
  }
}
