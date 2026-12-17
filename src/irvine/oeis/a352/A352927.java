package irvine.oeis.a352;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A352927 Numbers whose digits are nonzero, consecutive, and all increasing or all decreasing.
 * @author Georg Fischer, Gregory Morse
 */
public class A352927 extends FiniteSequence {

  /** Construct the sequence. */
  public A352927() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> values = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      for (int step = -1; step <= 1; step += 2) {
        long k = 0;
        for (int j = d; j >= 1 && j <= 9; j += step) {
          k = 10 * k + j;
          values.add(Z.valueOf(k));
        }
      }
    }
    for (final Z n : values) {
      add(n);
    }
  }
}
