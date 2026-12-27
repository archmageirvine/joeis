package irvine.oeis.a304;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A304105 Restricted growth sequence transform of A304104, a filter sequence related to how the divisors of n are expressed in Fibonacci number system.
 * @author Gregory Morse
 */
public class A304105 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A304105() {
    super(1, new A304104());
  }
}
