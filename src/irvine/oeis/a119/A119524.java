package irvine.oeis.a119;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A119524 Decimal expansion of Sum_{k &gt;= 1} ((-1)^A010051(k))/2^k.
 * @author Gregory Morse
 */
public class A119524 extends RapidRationalSum {

  /** Construct the sequence. */
  public A119524() {
    super(0, 1, -1, k -> new Q(Z.valueOf(k).isPrime() ? -1 : 1, Z.ONE.shiftLeft(k)));
  }
}
