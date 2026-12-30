package irvine.oeis.a285;

import irvine.oeis.a255.A255609;

/**
 * A285690 a(1) = 2; a(n + 1) = smallest prime &gt; a(n) such that a(n + 1) - a(n) is the product of five primes.
 * @author Gregory Morse
 */
public class A285690 extends A255609 {

  /** Construct the sequence. */
  public A285690() {
    super(5, 2);
  }
}
