package irvine.oeis.a062;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A062351 Palindromic primes with strictly increasing digits up to the middle and then strictly decreasing.
 * @author Georg Fischer, Gregory Morse
 */
public class A062351 extends FiniteSequence {

  protected A062351(final boolean increasing) {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> primes = new TreeSet<>();
    // Every even-length decimal palindrome is divisible by 11.
    primes.add(Z.valueOf(11));
    for (int mask = 1; mask < 1 << 10; ++mask) {
      final StringBuilder half = new StringBuilder();
      for (int i = 0; i < 10; ++i) {
        final int d = increasing ? i : 9 - i;
        if ((mask & (1 << d)) != 0) {
          half.append(d);
        }
      }
      if (half.charAt(0) != '0') {
        final Z p = new Z(half.toString() + half.reverse().substring(1));
        if (p.isProbablePrime()) {
          primes.add(p);
        }
      }
    }
    for (final Z p : primes) {
      add(p);
    }
  }

  /** Construct the sequence. */
  public A062351() {
    this(true);
  }
}
