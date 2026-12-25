package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A399080 G.f.: (Sum_{k&gt;=1} k*x^(2*k)/(1 - x^(2*k))) * Product_{k&gt;=1} (1 + x^k)/(1 - x^k).
 * @author Gregory Morse
 */
public class A399080 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A399080() {
    super(0, 2, n -> n == 0 ? 0 : Functions.SIGMA1.l(n));
  }
}
