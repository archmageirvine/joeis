package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000027;

/**
 * A378646 Dirichlet convolution of A000027 and A378643.
 * @author Gregory Morse
 */
public class A378646 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378646() {
    super(new A000027(), 1, new A378643(), 1);
  }
}
