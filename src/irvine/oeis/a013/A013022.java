package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013022 Expansion of e.g.f.: cosh(sinh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+43/4!*x^4-170/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013022 extends EgfSequence {

  /** Construct the sequence. */
  public A013022() {
    super(0, "cosh((sinh(x)+log(1+x)))");
  }
}
