package irvine.oeis.a349;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a250.A250469;
import irvine.oeis.a346.A346234;

/**
 * A349632 Dirichlet convolution of A250469 with A346234, which is Dirichlet inverse of A003961.
 * @author Gregory Morse
 */
public class A349632 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A349632() {
    super(new A250469(), 1, new A346234(), 1);
  }
}
