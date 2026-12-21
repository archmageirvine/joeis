package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144318 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 4 times.
 * @author Gregory Morse
 */
public class A144318 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144318() {
    super(1, 4, true);
  }
}
