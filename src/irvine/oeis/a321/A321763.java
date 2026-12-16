package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321763 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of s(v) in m(u), where H is Heinz number, m is monomial symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321763 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321763() {
    super(new A321925());
  }
}
