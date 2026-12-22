package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144366 Shifts 2 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144366 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144366() {
    super(2, 1, true);
  }
}
