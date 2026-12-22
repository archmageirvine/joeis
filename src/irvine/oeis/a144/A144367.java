package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144367 Shifts 3 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144367 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144367() {
    super(3, 1, true);
  }
}
