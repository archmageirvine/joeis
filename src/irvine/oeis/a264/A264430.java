package irvine.oeis.a264;

import irvine.oeis.a111.A111594;
import irvine.oeis.a187.A187761;

/**
 * A264430 Triangle read by rows, Bell transform of second order Bell numbers (A187761).
 * @author Gregory Morse
 */
public class A264430 extends A111594 {

  /** Construct the sequence. */
  public A264430() {
    super(0, new A187761());
  }
}
