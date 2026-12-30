package irvine.oeis.a285;

import irvine.oeis.a255.A255609;

/**
 * A285692 a(1) = 2; a(n + 1) = smallest prime &gt; a(n) such that a(n + 1) - a(n) is the product of 7 primes.
 * @author Gregory Morse
 */
public class A285692 extends A255609 {

  /** Construct the sequence. */
  public A285692() {
    super(7, 2);
  }
}
