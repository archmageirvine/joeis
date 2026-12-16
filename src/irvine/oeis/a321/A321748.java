package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321748 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of h(v) in m(u), where H is Heinz number, m is monomial symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321748 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321748() {
    super(new A321915());
  }
}
