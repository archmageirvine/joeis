package irvine.oeis.a307;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a014.A014197;

/**
 * A307853 Number of solutions to phi(a) + phi(b) = n, where phi is Euler's totient function A000010.
 * @author Gregory Morse
 */
public class A307853 extends PrependSequence {

  /** Construct the sequence. */
  public A307853() {
    super(1, new ConvolutionSequence(2, new A014197()), 0);
  }
}
