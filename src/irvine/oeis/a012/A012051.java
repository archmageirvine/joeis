package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012051 exp(sin(arctanh(x)))=1+x+1/2!*x^2+2/3!*x^3+5/4!*x^4+16/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012051 extends EgfSequence {

  /** Construct the sequence. */
  public A012051() {
    super(0, "exp(sin(atanh(x)))");
  }
}
