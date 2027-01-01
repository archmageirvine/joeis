package irvine.oeis.a380;

import irvine.oeis.a005.A005408;

/**
 * A380415 a(n) = phi(1 + phi(3 + phi(5 + ... + phi(2*n-1)))), where phi is Euler's totient function (A000010).
 * @author Gregory Morse
 */
public class A380415 extends A380354 {

  /** Construct the sequence. */
  public A380415() {
    super(new A005408());
  }
}
