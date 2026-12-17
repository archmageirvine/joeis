package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012898 Expansion of e.g.f.: sech(sin(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+69/4!*x^4-330/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012898 extends EgfSequence {

  /** Construct the sequence. */
  public A012898() {
    super(0, "sech((sin(x)+log(1+x)))");
  }
}
