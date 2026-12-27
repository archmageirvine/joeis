package irvine.oeis.a294;

import irvine.oeis.a052.A052409;
import irvine.oeis.a319.A319342;

/**
 * A294875 a(n) = Product_{d|n, d = x^k, with x,k &gt; 1} prime(A052409(d)-1).
 * @author Gregory Morse
 */
public class A294875 extends A319342 {

  /** Construct the sequence. */
  public A294875() {
    super(new A052409(), 1, false, false);
  }
}
