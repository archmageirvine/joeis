package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013481 sech(cos(x)-cosh(x)) = 1-12/4!*x^4+8288/8!*x^8-39475392/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013481 extends EgfSequence {

  /** Construct the sequence. */
  public A013481() {
    super(0, 4, "sech((cosh(x)-cos(x)))");
  }
}
