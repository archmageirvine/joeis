package irvine.oeis.a265;

import irvine.oeis.a000.A000005;

/**
 * A265578 LCM-transform of number of divisors function (A000005).
 * @author Gregory Morse
 */
public class A265578 extends A265576 {

  /** Construct the sequence. */
  public A265578() {
    super(new A000005());
  }
}
