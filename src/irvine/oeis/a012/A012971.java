package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012971 Expansion of e.g.f.: sech(arctan(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+77/4!*x^4-340/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012971 extends EgfSequence {

  /** Construct the sequence. */
  public A012971() {
    super(0, "sech((atan(x)+log(1+x)))");
  }
}
