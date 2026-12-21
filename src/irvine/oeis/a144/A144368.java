package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144368 Shifts 4 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144368 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144368() {
    super(4, 1, true);
  }
}
