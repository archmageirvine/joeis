package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321894 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of s(v) in f(u), where H is Heinz number, f is forgotten symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321894 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321894() {
    super(new A321930());
  }
}
