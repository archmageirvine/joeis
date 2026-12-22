package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144321 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 7 times.
 * @author Gregory Morse
 */
public class A144321 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144321() {
    super(1, 7, true);
  }
}
