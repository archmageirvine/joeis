package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144372 Shifts 8 places left under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144372 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144372() {
    super(8, 1, true);
  }
}
