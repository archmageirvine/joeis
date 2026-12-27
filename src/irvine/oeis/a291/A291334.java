package irvine.oeis.a291;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A291334 Numbers with two or more digits such that every two consecutive digits are a square.
 * @author Georg Fischer, Gregory Morse
 */
public class A291334 extends FiniteSequence {

  private static void search(final TreeSet<Integer> values, final int n) {
    for (int k = 4; k <= 9; ++k) {
      if (k * k / 10 == n % 10) {
        final int t = n * 10 + k * k % 10;
        values.add(t);
        search(values, t);
      }
    }
  }

  /** Construct the sequence. */
  public A291334() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      search(values, d);
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
