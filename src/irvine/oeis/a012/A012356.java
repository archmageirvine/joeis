package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012356 Arcsinh(tan(x)*log(x+1)) = 2/2!*x^2 - 3/3!*x^3 + 16/4!*x^4 - 50/5!*x^5 +...
 * @author Sean A. Irvine
 */
public class A012356 extends EgfSequence {

  /** Construct the sequence. */
  public A012356() {
    super(0, "asinh((tan(x)*log(1+x)))");
  }
}
