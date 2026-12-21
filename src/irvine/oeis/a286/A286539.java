package irvine.oeis.a286;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286539 Restricted growth sequence of A286538.
 * @author Gregory Morse
 */
public class A286539 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286539() {
    super(1, new A286538());
  }
}
