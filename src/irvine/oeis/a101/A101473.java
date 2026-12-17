package irvine.oeis.a101;

import irvine.oeis.gf.EgfSequence;

/**
 * A101473 Boustrophedon transform of the Jacobsthal numbers.
 *
 * E.g.f.: (sec(x) + tan(x))*(exp(2*x) - exp(-x))/3
 * @author Georg Fischer
 */
public class A101473 extends EgfSequence {

  /** Construct the sequence. */
  public A101473() {
    super(0, "((sec(x)+tan(x))*(exp((2*x))-exp((-x))))/3");
  }
}
