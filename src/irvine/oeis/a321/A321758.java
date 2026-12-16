package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321758 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of h(v) in s(u), where H is Heinz number, h is homogeneous symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321758 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321758() {
    super(new A321922());
  }
}
