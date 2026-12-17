package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012362 arcsinh(tan(x)*exp(x)) = x+2/2!*x^2+4/3!*x^3-60/5!*x^5-488/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012362 extends EgfSequence {

  /** Construct the sequence. */
  public A012362() {
    super(0, "asinh((tan(x)*exp(x)))");
  }
}
