package irvine.oeis.a342;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000012;
import irvine.oeis.a045.A045778;

/**
 * A342086 Number of strict factorizations of divisors of n.
 * @author Gregory Morse
 */
public class A342086 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A342086() {
    super(1, new A045778(), 1, new A000012(), 0);
  }
}
