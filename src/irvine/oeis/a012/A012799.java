package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012799 sec(sec(x)*tan(x))=1+1/2!*x^2+25/4!*x^4+1177/6!*x^6+98705/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012799 extends EgfSequence {

  /** Construct the sequence. */
  public A012799() {
    super(0, 2, "sec((sec(x)*tan(x)))");
  }
}
