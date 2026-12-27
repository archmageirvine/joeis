package irvine.oeis.a319;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A319343 Filter sequence combining the prime signature of phi(d) from all proper divisors d of n.
 * @author Gregory Morse
 */
public class A319343 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A319343() {
    super(1, new A319342());
  }
}
