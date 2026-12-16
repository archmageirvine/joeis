package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321888 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of f(v) in p(u), where H is Heinz number, p is power sum symmetric functions, and f is forgotten symmetric functions.
 * @author Gregory Morse
 */
public class A321888 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321888() {
    super(new A321928());
  }
}
