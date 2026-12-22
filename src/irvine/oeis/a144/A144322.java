package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144322 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 8 times.
 * @author Gregory Morse
 */
public class A144322 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144322() {
    super(1, 8, true);
  }
}
