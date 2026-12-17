package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012326 sec(arcsin(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+33/4!*x^4+220/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012326 extends EgfSequence {

  /** Construct the sequence. */
  public A012326() {
    super(0, "sec((asin(x)*exp(x)))");
  }
}
