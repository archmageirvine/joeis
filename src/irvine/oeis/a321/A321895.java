package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321895 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of p(v) in M(u), where H is Heinz number, M is augmented monomial symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321895 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321895() {
    super(new A321931());
  }
}
