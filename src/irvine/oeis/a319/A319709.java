package irvine.oeis.a319;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A319709 Filter sequence combining primorial base representations of the proper divisors of n; Restricted growth sequence transform of A319708.
 * @author Gregory Morse
 */
public class A319709 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A319709() {
    super(1, new A319708());
  }
}
