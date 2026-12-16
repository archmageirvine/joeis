package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321892 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of f(v) in s(u), where H is Heinz number, f is forgotten symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321892 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321892() {
    super(new A321929());
  }
}
