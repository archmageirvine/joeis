package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A344462 Number of pairs (d1,d2) of divisors of n such that d1 &lt; d2 and d2^2 + d1*(n - d2)^2 = n^2.
 * @author Gregory Morse
 */
public class A344462 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A344462() {
    super(1, 1, true, (n, x, y) -> y.equals(n) || x.multiply(n.subtract(y)).equals(n.add(y)) ? Z.ONE : Z.ZERO);
  }
}
