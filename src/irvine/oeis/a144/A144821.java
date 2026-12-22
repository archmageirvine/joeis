package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144821 Shifts left when Dirichlet convolution with a (DC:(b,a)-&gt;c) applied 8 times.
 * @author Gregory Morse
 */
public class A144821 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144821() {
    super(1, 8, false);
  }
}
