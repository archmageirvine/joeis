package irvine.oeis.a304;

import irvine.oeis.a319.A319342;

/**
 * A304104 a(n) = Product_{d|n, d&gt;1} prime(A304101(d)-1).
 * @author Gregory Morse
 */
public class A304104 extends A319342 {

  /** Construct the sequence. */
  public A304104() {
    super(new A304101().skip(), 1, false, false);
  }
}
