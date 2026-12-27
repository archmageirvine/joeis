package irvine.oeis.a304;

import irvine.oeis.a319.A319342;

/**
 * A304102 a(n) = Product_{d|n, d&lt;n} prime(A304101(d)-1).
 * @author Gregory Morse
 */
public class A304102 extends A319342 {

  /** Construct the sequence. */
  public A304102() {
    super(new A304101().skip(), 1, true, true);
  }
}
