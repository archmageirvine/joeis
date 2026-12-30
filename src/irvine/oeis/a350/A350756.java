package irvine.oeis.a350;

import irvine.oeis.FigurateDivisorSieve;

/**
 * A350756 Integers whose number of divisors that are triangular numbers sets a new record.
 * @author Gregory Morse
 */
public class A350756 extends FigurateDivisorSieve {

  /** Construct the sequence. */
  public A350756() {
    super(k -> k * (k + 1L) / 2, 1, true);
  }
}
