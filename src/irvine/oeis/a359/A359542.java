package irvine.oeis.a359;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a341.A341999;

/**
 * A359542 Inverse M\u00f6bius transform of A341999, which is the characteristic function of numbers that will never reach zero when iterated with the arithmetic derivative.
 * @author Gregory Morse
 */
public class A359542 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A359542() {
    super(new A000012(), 0, new A341999(), 0);
  }
}
