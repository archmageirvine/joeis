package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144817 Shifts left when Dirichlet convolution with a (DC:(b,a)-&gt;c) applied twice.
 * @author Gregory Morse
 */
public class A144817 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144817() {
    super(1, 2, false);
  }
}
