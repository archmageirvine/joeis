package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A248696 Decimal expansion of sum_{n &gt;= 1} (2n)!/(1!*2!*...*n!).
 * @author Gregory Morse
 */
public class A248696 extends RapidRationalSum {

  /** Construct the sequence. */
  public A248696() {
    super(3, 1, 8,
      k -> new Q(Functions.FACTORIAL.z(2 * k), Functions.SUPERFACTORIAL.z(k)));
  }
}
