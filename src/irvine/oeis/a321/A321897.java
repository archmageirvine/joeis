package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321897 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of p(v) in h(u) * Product_i u_i!, where H is Heinz number, h is homogeneous symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321897 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321897() {
    super(new A321933());
  }
}
