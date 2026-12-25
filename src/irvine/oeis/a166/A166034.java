package irvine.oeis.a166;

import irvine.oeis.prime.ConsecutivePrimePowerFilter;

/**
 * A166034 Primes which are equal to the sum of three consecutive primes minus 2.
 * @author Gregory Morse
 */
public class A166034 extends ConsecutivePrimePowerFilter {

  /** Construct the sequence. */
  public A166034() {
    super(3, 1, -2, 0, Mode.PRIME);
  }
}
