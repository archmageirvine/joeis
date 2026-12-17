package irvine.oeis.a217;

import irvine.oeis.gf.EgfSequence;

/**
 * A217486 Binomial convolution of the numbers in sequence A080253.
 *
 * E.g.f.: exp(2*x)/(2-exp(2*x))^2
 * @author Georg Fischer
 */
public class A217486 extends EgfSequence {

  /** Construct the sequence. */
  public A217486() {
    super(0, "exp((2*x))/((2-exp((2*x)))^2)");
  }
}
