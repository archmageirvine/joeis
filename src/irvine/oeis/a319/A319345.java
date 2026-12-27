package irvine.oeis.a319;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A319345 Filter sequence combining the prime signature of phi(d) from all divisors d &gt; 1 of n.
 * @author Gregory Morse
 */
public class A319345 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A319345() {
    super(1, new A319344());
  }
}
