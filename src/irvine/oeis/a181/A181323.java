package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A181323 Number of ways of placing n rods of length 3 in a 3x3x3 cubic lattice without any two rods intersecting (0 &lt;= n &lt;= 9).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A181323 extends FiniteSequence {

  private static void count(final int[] rods, final int[] counts, final int used, final int start, final int n) {
    ++counts[n];
    for (int k = start; k < rods.length; ++k) {
      if ((rods[k] & used) == 0) {
        count(rods, counts, used | rods[k], k + 1, n + 1);
      }
    }
  }

  /** Construct the sequence. */
  public A181323() {
    super(0, FINITE, new Z[0]);
    final int[] rods = new int[27];
    int k = 0;
    for (int i = 0; i < 3; ++i) {
      for (int j = 0; j < 3; ++j) {
        for (int t = 0; t < 3; ++t) {
          rods[k] |= 1 << (9 * i + 3 * j + t);
          rods[k + 1] |= 1 << (9 * i + 3 * t + j);
          rods[k + 2] |= 1 << (9 * t + 3 * i + j);
        }
        k += 3;
      }
    }
    final int[] counts = new int[10];
    count(rods, counts, 0, 0, 0);
    for (final int c : counts) {
      add(Z.valueOf(c));
    }
  }
}
