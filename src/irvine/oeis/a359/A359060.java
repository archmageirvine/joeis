package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A359060 Decimal expansion of Sum_{n &gt;= 1} sigma_4(n)/n!.
 * @author Gregory Morse
 */
public class A359060 extends RapidRationalSum {

  /** Construct the sequence. */
  public A359060() {
    super(2, 1, 8, k -> new Q(Functions.SIGMA.z(4, k), Functions.FACTORIAL.z(k)));
  }
}
