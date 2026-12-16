package irvine.oeis.a321;

import irvine.oeis.HeinzTransitionRows;

/**
 * A321752 Irregular triangle read by rows where T(H(u),H(v)) is the coefficient of e(v) in p(u), where H is Heinz number, e is elementary symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321752 extends HeinzTransitionRows {

  /** Construct the sequence. */
  public A321752() {
    super(new A321918());
  }
}
