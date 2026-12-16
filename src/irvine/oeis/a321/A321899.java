package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321899 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of p(v) in F(u), where H is Heinz number, F is augmented forgotten symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321899 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321899() {
    super(new A321934());
  }
}
