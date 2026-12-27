package irvine.oeis.a264;

import irvine.oeis.triangle.Inverse;

/**
 * A264431 Triangle read by rows, inverse Bell transform of second order Bell numbers (A187761).
 * @author Gregory Morse
 */
public class A264431 extends Inverse {

  /** Construct the sequence. */
  public A264431() {
    super(0, new A264430());
  }
}
