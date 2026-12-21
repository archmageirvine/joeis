package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A227988 Decimal expansion of Sum_{n &gt;= 1} sigma_1(n)/n!.
 * @author Gregory Morse
 */
public class A227988 extends RapidRationalSum {

  /** Construct the sequence. */
  public A227988() {
    super(1, 1, 8, k -> new Q(Functions.SIGMA1.z(k), Functions.FACTORIAL.z(k)));
  }
}
