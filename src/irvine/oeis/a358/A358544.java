package irvine.oeis.a358;

import irvine.oeis.FigurateDivisorSieve;

/**
 * A358544 a(n) is the smallest number with exactly n divisors that are centered triangular numbers.
 * @author Gregory Morse
 */
public class A358544 extends FigurateDivisorSieve {

  /** Construct the sequence. */
  public A358544() {
    super(k -> 3L * k * (k - 1) / 2 + 1, 1, false);
  }
}
