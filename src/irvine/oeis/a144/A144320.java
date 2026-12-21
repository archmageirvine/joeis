package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144320 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 6 times.
 * @author Gregory Morse
 */
public class A144320 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144320() {
    super(1, 6, true);
  }
}
