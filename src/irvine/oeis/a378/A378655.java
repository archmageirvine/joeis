package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a153.A153881;

/**
 * A378655 Dirichlet convolution of A153881 with the Dirichlet inverse of A103977.
 * @author Gregory Morse
 */
public class A378655 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378655() {
    super(new A153881(), 1, new A378643(), 1);
  }
}
