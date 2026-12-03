package irvine.oeis.a305;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a175.A175851;

/**
 * A305791 Dirichlet convolution of A175851 with itself.
 * @author Gregory Morse
 */
public class A305791 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A305791() {
    super(new A175851(), 1);
  }
}
