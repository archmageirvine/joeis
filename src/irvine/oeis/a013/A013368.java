package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013368 sech(sin(x)-arctan(x))=1-10/6!*x^6+1288/8!*x^8-152934/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013368 extends EgfSequence {

  /** Construct the sequence. */
  public A013368() {
    super(0, 2, "sech((sin(x)-atan(x)))");
  }
}
