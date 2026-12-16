package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321746 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of e(v) in m(u), where H is Heinz number, m is monomial symmetric functions, and e is elementary symmetric functions.
 * @author Gregory Morse
 */
public class A321746 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321746() {
    super(new A321914());
  }
}
