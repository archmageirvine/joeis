package irvine.oeis.a265;

import irvine.oeis.a000.A000010;

/**
 * A265575 LCM-transform of Euler totient numbers (A000010).
 * @author Gregory Morse
 */
public class A265575 extends A265576 {

  /** Construct the sequence. */
  public A265575() {
    super(new A000010());
  }
}
