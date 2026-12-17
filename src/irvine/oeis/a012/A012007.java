package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012007 cosh(log(cos(x))) = 1+3/4!*x^4+30/6!*x^6+693/8!*x^8+25260/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012007 extends EgfSequence {

  /** Construct the sequence. */
  public A012007() {
    super(0, 2, "cosh(log(cos(x)))");
  }
}
