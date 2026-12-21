package irvine.oeis.a305;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A305815 Restricted growth sequence transform of A305814, a filter sequence constructed from the GF(2)[X]-factorization signatures of the divisors of n.
 * @author Gregory Morse
 */
public class A305815 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A305815() {
    super(1, new A305814());
  }
}
