package irvine.oeis.a318;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A318839 Restricted growth sequence transform of A318838.
 * @author Gregory Morse
 */
public class A318839 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A318839() {
    super(1, new A318838());
  }
}
