package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321886 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of m(v) in f(u), where H is Heinz number, m is monomial symmetric functions, and f is forgotten symmetric functions.
 * @author Gregory Morse
 */
public class A321886 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321886() {
    super(new A321927());
  }
}
