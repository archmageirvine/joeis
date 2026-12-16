package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321759 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of s(v) in h(u), where H is Heinz number, h is homogeneous symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321759 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321759() {
    super(new A321923());
  }
}
