package irvine.oeis.a101;

import irvine.oeis.gf.EgfSequence;

/**
 * A101480 E.g.f. (1/cosh(x)+tanh(x))*(exp(2*x)-exp(-x))/3.
 *
 * E.g.f.: (1/cosh(x)+tanh(x))*(exp(2*x)-exp(-x))/3
 * @author Georg Fischer
 */
public class A101480 extends EgfSequence {

  /** Construct the sequence. */
  public A101480() {
    super(0, "(((1/cosh(x))+tanh(x))*(exp((2*x))-exp((-x))))/3");
  }
}
