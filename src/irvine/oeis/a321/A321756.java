package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321756 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of s(v) in e(u), where H is Heinz number, e is elementary symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321756 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321756() {
    super(new A321921());
  }
}
