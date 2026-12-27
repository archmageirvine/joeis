package irvine.oeis.a173;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A173071 Palindromic mountain primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A173071 extends FiniteSequence {

  /** Construct the sequence. */
  public A173071() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> primes = new TreeSet<>();
    // Choose the increasing left side, from height 1 to the peak.
    for (int mask = 1; mask < 256; ++mask) {
      long left = 1;
      for (int d = 2; d <= 9; ++d) {
        if ((mask & (1 << (d - 2))) != 0) {
          left = 10 * left + d;
        }
      }
      long value = left;
      for (long t = left / 10; t > 0; t /= 10) {
        value = 10 * value + t % 10;
      }
      if (Z.valueOf(value).isPrime()) {
        primes.add(Z.valueOf(value));
      }
    }
    for (final Z p : primes) {
      add(p);
    }
  }
}
