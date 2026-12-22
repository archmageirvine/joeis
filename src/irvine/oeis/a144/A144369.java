package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144369 Shifts 5 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144369 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144369() {
    super(5, 1, true);
  }
}
