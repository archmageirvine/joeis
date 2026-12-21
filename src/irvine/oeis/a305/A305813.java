package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305813 Restricted growth sequence transform of A305812, a filter sequence constructed from the GF(2)[X]-factorization signatures of the proper divisors of n.
 * @author Gregory Morse
 */
public class A305813 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305813() {
    super(1, new A305812());
  }
}
