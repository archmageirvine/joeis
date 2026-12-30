package irvine.oeis.a130;

import irvine.oeis.FigurateDivisorSieve;

/**
 * A130317 Smallest number having exactly n triangular divisors.
 * @author Gregory Morse
 */
public class A130317 extends FigurateDivisorSieve {

  /** Construct the sequence. */
  public A130317() {
    super(k -> k * (k + 1L) / 2, 1, false);
  }
}
