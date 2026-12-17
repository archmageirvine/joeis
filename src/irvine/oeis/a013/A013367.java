package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013367 sec(sin(x)-arctan(x))=1+10/6!*x^6-1288/8!*x^8+152934/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013367 extends EgfSequence {

  /** Construct the sequence. */
  public A013367() {
    super(0, 2, "sec((sin(x)-atan(x)))");
  }
}
