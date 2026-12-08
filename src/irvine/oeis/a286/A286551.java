package irvine.oeis.a286;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286551 Restricted growth sequence of A286550 (= A252755(n) - n).
 * @author Gregory Morse
 */
public class A286551 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286551() {
    super(0, new A286550());
  }
}
