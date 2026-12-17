package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013366 cosh(sin(x)-arctan(x))=1+10/6!*x^6-1288/8!*x^8+152934/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013366 extends EgfSequence {

  /** Construct the sequence. */
  public A013366() {
    super(0, 2, "cosh((sin(x)-atan(x)))");
  }
}
