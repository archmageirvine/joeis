package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144371 Shifts 7 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144371 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144371() {
    super(7, 1, true);
  }
}
