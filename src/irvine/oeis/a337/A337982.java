package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.transform.DivisorPairSumSequence;

/**
 * A337982 Number of pairs of divisors of 2n, (d1,d2) such that d1 &lt; d2 and d1 + d2 is prime.
 * @author Gregory Morse
 */
public class A337982 extends DivisorPairSumSequence {

  /** Construct the sequence. */
  public A337982() {
    super(1, 2, true, (n, x, y) -> x.add(y).isProbablePrime() ? Z.ONE : Z.ZERO);
  }
}
