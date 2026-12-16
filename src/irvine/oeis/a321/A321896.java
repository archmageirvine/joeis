package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321896 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of p(v) in e(u) * Product_i u_i!, where H is Heinz number, e is elementary symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321896 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321896() {
    super(new A321932());
  }
}
