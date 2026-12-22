package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144370 Shifts 6 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144370 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144370() {
    super(6, 1, true);
  }
}
