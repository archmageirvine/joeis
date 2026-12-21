package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144323 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 9 times.
 * @author Gregory Morse
 */
public class A144323 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144323() {
    super(1, 9, true);
  }
}
