package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144822 Shifts left when Dirichlet convolution with a (DC:(b,a)-&gt;c) applied 9 times.
 * @author Gregory Morse
 */
public class A144822 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144822() {
    super(1, 9, false);
  }
}
