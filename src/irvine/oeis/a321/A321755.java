package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321755 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of e(v) in s(u), where H is Heinz number, e is elementary symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321755 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321755() {
    super(new A321920());
  }
}
