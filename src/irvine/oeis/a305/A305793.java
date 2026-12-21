package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305793 Restricted growth sequence transform of A305792, a filter sequence constructed from binary expansions of the proper divisors of n.
 * @author Gregory Morse
 */
public class A305793 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305793() {
    super(1, new A305792());
  }
}
