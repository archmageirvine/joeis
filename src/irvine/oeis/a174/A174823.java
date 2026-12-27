package irvine.oeis.a174;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A174823 Numbers n such that the union of the decimal digits of n^2 and n^3 contains every decimal digit exactly three times.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A174823 extends FiniteSequence {

  private static boolean matches(final long n) {
    final int[] counts = new int[10];
    for (long m = n * n; m > 0; m /= 10) {
      if (++counts[(int) (m % 10)] > 3) {
        return false;
      }
    }
    for (long m = n * n * n; m > 0; m /= 10) {
      if (++counts[(int) (m % 10)] > 3) {
        return false;
      }
    }
    for (final int count : counts) {
      if (count != 3) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A174823() {
    // A 30-digit concatenation is possible only for six-digit roots.
    super(1, FINITE, IntStream.range(100000, 1000000).filter(A174823::matches).toArray());
  }
}
