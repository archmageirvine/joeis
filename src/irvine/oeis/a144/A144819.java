package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144819 Shifts left when Dirichlet convolution with a (DC:(b,a)-&gt;c) applied 5 times.
 * @author Gregory Morse
 */
public class A144819 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144819() {
    super(1, 5, false);
  }
}
