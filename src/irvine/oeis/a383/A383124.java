package irvine.oeis.a383;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a382.A382883;

/**
 * A383124 a(n) = Sum_{d|n} A382883(d)*(n/d).
 * @author Gregory Morse
 */
public class A383124 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A383124() {
    super(1, new A382883(), 1, new A000027(), 1);
  }
}
