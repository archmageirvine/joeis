package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a008.A008683;
import irvine.oeis.a103.A103977;

/**
 * A378644 M\u00f6bius transform of A103977.
 * @author Gregory Morse
 */
public class A378644 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378644() {
    super(new A008683(), 1, new A103977(), 1);
  }
}
