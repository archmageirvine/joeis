package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144820 Shifts left when Dirichlet convolution with a (DC:(b,a)-&gt;c) applied 6 times.
 * @author Gregory Morse
 */
public class A144820 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144820() {
    super(1, 6, false);
  }
}
