package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321749 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of e(v) in h(u) or, equivalently, the coefficient of h(v) in e(u), where H is Heinz number, e is elementary symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321749 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321749() {
    super(new A321916());
  }
}
