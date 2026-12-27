package irvine.oeis.a307;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A307179 Numbers k such that k = i*j = 6*i + j, where i and j are integers.
 * @author Georg Fischer, Gregory Morse
 */
public class A307179 extends FiniteSequence {

  /** Construct the sequence. */
  public A307179() {
    super(1, FINITE, new Z[0]);
    // (i-1)(j-6) = 6.
    final TreeSet<Integer> values = new TreeSet<>();
    for (int d = -6; d <= 6; ++d) {
      if (d != 0 && 6 % d == 0) {
        values.add((d + 1) * (6 / d + 6));
      }
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
