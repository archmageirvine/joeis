package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003017 Expansion of 1/(1 - x*exp(x) + x^2*exp(2*x) - x^3*exp(3*x)).
 * @author Sean A. Irvine
 */
public class A003017 extends EgfSequence {

  /** Construct the sequence. */
  public A003017() {
    super(0, "1/(1-x*exp(x)+x^2*exp(2*x)-x^3*exp(3*x))");
  }
}
