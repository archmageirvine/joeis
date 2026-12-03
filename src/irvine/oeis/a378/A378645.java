package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a055.A055615;
import irvine.oeis.a103.A103977;

/**
 * A378645 Dirichlet convolution of A055615 and A103977.
 * @author Gregory Morse
 */
public class A378645 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378645() {
    super(new A055615(), 1, new A103977(), 1);
  }
}
