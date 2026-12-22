package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144818 Shifts left when Dirichlet convolution with a (DC:(b,a)-&gt;c) applied 4 times.
 * @author Gregory Morse
 */
public class A144818 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144818() {
    super(1, 4, false);
  }
}
