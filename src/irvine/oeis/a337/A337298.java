package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337298 Sum of the coordinates of all relatively prime pairs of divisors of n, (d1,d2), such that d1 &lt;= d2.
 * @author Gregory Morse
 */
public class A337298 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337298() {
    super(1, 1, false, (n, x, y) -> x.gcd(y).isOne() ? x.add(y) : Z.ZERO);
  }
}
