package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321750 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of m(v) in p(u), where H is Heinz number, m is monomial symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321750 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321750() {
    super(new A321917());
  }
}
