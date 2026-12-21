package irvine.oeis.a286;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286581 Restricted growth sequence transform of A286580.
 * @author Gregory Morse
 */
public class A286581 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286581() {
    super(0, new A286580());
  }
}
