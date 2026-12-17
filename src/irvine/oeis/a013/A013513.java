package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013513 cosh(sec(x)-sech(x)) = 1+12/4!*x^4+8512/8!*x^8+34406592/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013513 extends EgfSequence {

  /** Construct the sequence. */
  public A013513() {
    super(0, 4, "cosh((sec(x)-sech(x)))");
  }
}
