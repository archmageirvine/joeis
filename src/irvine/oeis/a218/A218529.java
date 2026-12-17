package irvine.oeis.a218;

import irvine.oeis.gf.EgfSequence;

/**
 * A218529 Binomial transform of -1, -1, 1, 2, -5, -16, ... (signed variant of A000111).
 *
 * E.g.f.: exp(x)*(1-exp(2*x)-2*exp(x))/(1+exp(2*x))
 * @author Georg Fischer
 */
public class A218529 extends EgfSequence {

  /** Construct the sequence. */
  public A218529() {
    super(0, "(exp(x)*((1-exp((2*x)))-(2*exp(x))))/(1+exp((2*x)))");
  }
}
