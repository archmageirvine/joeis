package irvine.oeis.a286;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286537 Restricted growth sequence of A286536.
 * @author Gregory Morse
 */
public class A286537 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286537() {
    super(1, new A286536());
  }
}
