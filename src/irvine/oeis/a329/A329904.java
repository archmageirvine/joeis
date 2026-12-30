package irvine.oeis.a329;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A329904 Position of A329899(n) in A025487.
 * @author Gregory Morse
 */
public class A329904 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A329904() {
    super(1, new A329899());
  }
}
