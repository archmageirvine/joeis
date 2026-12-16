package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321742 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of m(v) in e(u), where H is Heinz number, m is monomial symmetric functions, and e is elementary symmetric functions.
 * @author Gregory Morse
 */
public class A321742 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321742() {
    super(new A321912());
  }
}
