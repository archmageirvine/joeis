package irvine.oeis.a359;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a328.A328308;

/**
 * A359541 Inverse M\u00f6bius transform of A328308, which is the characteristic function of numbers that eventually reach zero when iterated with the arithmetic derivative.
 * @author Gregory Morse
 */
public class A359541 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A359541() {
    super(new A000012(), 0, new A328308(), 0);
  }
}
