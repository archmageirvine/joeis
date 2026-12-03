package irvine.oeis.a349;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.a346.A346479;

/**
 * A349631 Dirichlet convolution of A003961 with A346479, which is Dirichlet inverse of A250469.
 * @author Gregory Morse
 */
public class A349631 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A349631() {
    super(new A003961(), 1, new A346479(), 1);
  }
}
