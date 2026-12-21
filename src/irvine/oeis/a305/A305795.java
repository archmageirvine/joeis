package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305795 Restricted growth sequence transform of A305794, a filter sequence constructed from the binary expansions of the divisors of n.
 * @author Gregory Morse
 */
public class A305795 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305795() {
    super(1, new A305794());
  }
}
