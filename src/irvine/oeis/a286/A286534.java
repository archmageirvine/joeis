package irvine.oeis.a286;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A286534 Restricted growth sequence of A286557.
 * @author Gregory Morse
 */
public class A286534 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A286534() {
    super(0, new A286557());
  }
}
