package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321765 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of s(v) in p(u), where H is Heinz number, p is power sum symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321765 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321765() {
    super(new A321926());
  }
}
