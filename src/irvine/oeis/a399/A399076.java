package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.oeis.recur.OverpartitionConvolutionSequence;

/**
 * A399076 G.f.: (Sum_{k&gt;=1} x^(3*k)/(1 - x^(3*k))) * Product_{k&gt;=1} (1 + x^k)/(1 - x^k).
 * @author Gregory Morse
 */
public class A399076 extends OverpartitionConvolutionSequence {

  /** Construct the sequence. */
  public A399076() {
    super(0, 3, n -> n == 0 ? 0 : Functions.SIGMA0.l(n));
  }
}
