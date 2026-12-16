package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321744 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of m(v) in h(u), where H is Heinz number, m is monomial symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321744 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321744() {
    super(new A321913());
  }
}
