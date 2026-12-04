package irvine.oeis.a353;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a332.A332823;

/**
 * A353354 Inverse M\u00f6bius transform of A332823.
 * @author Gregory Morse
 */
public class A353354 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A353354() {
    super(new A000012(), 0, new A332823(), 1);
  }
}
