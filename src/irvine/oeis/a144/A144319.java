package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144319 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 5 times.
 * @author Gregory Morse
 */
public class A144319 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144319() {
    super(1, 5, true);
  }
}
