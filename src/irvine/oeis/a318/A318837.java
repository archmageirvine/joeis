package irvine.oeis.a318;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A318837 Restricted growth sequence transform of A318836.
 * @author Gregory Morse
 */
public class A318837 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A318837() {
    super(1, new A318836());
  }
}
