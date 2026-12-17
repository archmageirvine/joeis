package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012491 sec(cos(x)*arcsin(x))=1+1/2!*x^2-3/4!*x^4-75/6!*x^6+1337/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012491 extends EgfSequence {

  /** Construct the sequence. */
  public A012491() {
    super(0, 2, "sec((cos(x)*asin(x)))");
  }
}
