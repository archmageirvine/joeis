package irvine.oeis.a349;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a323.A323411;

/**
 * A349616 Dirichlet convolution of A000027 (the identity function) with the Dirichlet inverse of the inverse permutation of EKG-permutation.
 * permutation of EKG-permutation.
 * @author Gregory Morse
 */
public class A349616 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A349616() {
    super(new A000027(), 1, new A323411(), 1);
  }
}
