package irvine.oeis.a377;

import irvine.oeis.a024.A024675;
import irvine.oeis.a091.A091050;

/**
 * A377381 a(n) is the number of divisors of n that are interprime numbers (A024675).
 * @author Gregory Morse
 */
public class A377381 extends A091050 {

  /** Construct the sequence. */
  public A377381() {
    super(new A024675(), true, false);
  }
}
