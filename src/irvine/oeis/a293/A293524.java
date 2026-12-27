package irvine.oeis.a293;

import irvine.oeis.a052.A052409;
import irvine.oeis.a319.A319342;

/**
 * A293524 a(n) = Product_{d|n, d&gt;1} prime(A052409(d)).
 * @author Gregory Morse
 */
public class A293524 extends A319342 {

  /** Construct the sequence. */
  public A293524() {
    super(new A052409(), 0, false, false);
  }
}
