package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A227989 Decimal expansion of Sum_{n &gt;= 1} sigma_2(n)/n!.
 * @author Gregory Morse
 */
public class A227989 extends RapidRationalSum {

  /** Construct the sequence. */
  public A227989() {
    super(1, 1, 8, k -> new Q(Functions.SIGMA.z(2, k), Functions.FACTORIAL.z(k)));
  }
}
