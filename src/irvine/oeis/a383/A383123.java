package irvine.oeis.a383;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a008.A008683;
import irvine.oeis.a382.A382883;

/**
 * A383123 The M\u00f6bius transform of A382883.
 * @author Gregory Morse
 */
public class A383123 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A383123() {
    super(1, new A382883(), 1, new A008683(), 1);
  }
}
