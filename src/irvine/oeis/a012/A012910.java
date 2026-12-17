package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012910 E.g.f.: sech(arcsin(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+53/4!*x^4-310/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012910 extends EgfSequence {

  /** Construct the sequence. */
  public A012910() {
    super(0, "sech((asin(x)+log(1+x)))");
  }
}
