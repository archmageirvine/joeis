package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * State complexity of the least-significant-digit-first automaton for
 * the periodic word with a distinct symbol at each position of its period.
 * @author Gregory Morse
 */
public final class PeriodicWordStateComplexity {

  private PeriodicWordStateComplexity() { }

  /**
   * Count distinct subsequences obtained by taking every base^k-th term,
   * with initial index from 0 to base^k - 1.
   * @param base numeration base, at least 2
   * @param period positive period length
   * @return the number of states
   */
  public static Z count(final long base, final long period) {
    if (base < 2 || period < 1) {
      throw new IllegalArgumentException();
    }
    // A subsequence is determined by its stride and offset modulo the period.
    // Strip the factors shared with the base to find the transient strides.
    long coprime = period;
    long offsets = 1;
    Z count = Z.ZERO;
    long gcd;
    while ((gcd = Functions.GCD.l(coprime, base)) > 1) {
      count = count.add(offsets);
      coprime /= gcd;
      offsets = offsets > period / base ? period : offsets * base;
    }
    // Each stride in the eventual cycle attains all offsets at large enough k.
    return count.add(Functions.ORDER.z(coprime, Z.valueOf(base % coprime)).multiply(period));
  }
}
