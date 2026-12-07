package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a008.A008683;

/**
 * A378649 M\u00f6bius transform of A378647.
 * @author Gregory Morse
 */
public class A378649 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378649() {
    super(new A008683(), 1, new A378647(), 1);
  }
}
