package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;

/**
 * A144317 Shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied 3 times.
 * @author Gregory Morse
 */
public class A144317 extends DirichletShiftSequence {

  /** Construct the sequence. */
  public A144317() {
    super(1, 3, true);
  }
}
