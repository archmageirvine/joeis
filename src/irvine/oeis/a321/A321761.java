package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321761 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of m(v) in s(u), where H is Heinz number, m is monomial symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321761 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321761() {
    super(new A321924());
  }
}
