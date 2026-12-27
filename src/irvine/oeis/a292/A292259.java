package irvine.oeis.a292;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A292259 Restricted growth sequence transform of A292258; filter constructed from the prime signatures of the sequence [n, floor(n/2), floor(n/4), ..., 1].
 * @author Gregory Morse
 */
public class A292259 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A292259() {
    super(1, new A292258());
  }
}
