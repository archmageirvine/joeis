package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321900 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of p(v) in S(u), where H is Heinz number, p is power sum symmetric functions, and S is augmented Schur functions.
 * @author Gregory Morse
 */
public class A321900 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321900() {
    super(new A321935());
  }
}
