package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337176 Number of pairs of divisors of n, (d1,d2), such that d1 &lt;= d2 and d1*d2 &lt; sqrt(n).
 * @author Gregory Morse
 */
public class A337176 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337176() {
    super(1, 1, false, (n, x, y) -> x.multiply(y).square().compareTo(n) < 0 ? Z.ONE : Z.ZERO);
  }
}
