package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012591 tanh(arcsinh(x)*exp(x)) = x+2/2!*x^2-24/4!*x^4-140/5!*x^5-200/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012591 extends EgfSequence {

  /** Construct the sequence. */
  public A012591() {
    super(0, "tanh((asinh(x)*exp(x)))");
  }
}
