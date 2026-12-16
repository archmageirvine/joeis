package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321754 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of h(v) in p(u), where H is Heinz number, p is power sum symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321754 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321754() {
    super(new A321919());
  }
}
