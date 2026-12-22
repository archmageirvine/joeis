package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144316 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied twice.
 * @author Gregory Morse
 */
public class A144316 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144316() {
    super(1, 2, true);
  }
}
