package irvine.oeis.a383;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a382.A382883;

/**
 * A383104 Inverse M\u00f6bius transform of A382883.
 * @author Gregory Morse
 */
public class A383104 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A383104() {
    super(1, new A382883(), 1, new A000012(), 1);
  }
}
