package irvine.oeis.a286;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286532 Restricted growth sequence of A286553.
 * @author Gregory Morse
 */
public class A286532 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286532() {
    super(0, new A286553());
  }
}
