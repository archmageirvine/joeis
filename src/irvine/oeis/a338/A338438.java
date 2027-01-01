package irvine.oeis.a338;

import irvine.oeis.a335.A335088;

/**
 * A338438 a(n) = n! * [x^n] Product_{k=1..n, gcd(n,k) = 1} (1 + x^k/k!).
 * @author Gregory Morse
 */
public class A338438 extends A335088 {

  /** Construct the sequence. */
  public A338438() {
    super(false, true);
  }
}
