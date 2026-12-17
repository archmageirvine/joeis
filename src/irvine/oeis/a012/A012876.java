package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012876 sec(sech(x)*log(x+1))=1+1/2!*x^2-3/3!*x^3+4/4!*x^4-40/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012876 extends EgfSequence {

  /** Construct the sequence. */
  public A012876() {
    super(0, "sec((sech(x)*log(1+x)))");
  }
}
