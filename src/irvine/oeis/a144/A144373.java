package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144373 Shifts 9 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144373 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144373() {
    super(9, 1, true);
  }
}
