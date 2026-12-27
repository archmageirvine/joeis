package irvine.oeis.a331;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A331719 Number of nonequivalent 5-column binary matrices with n ones in every column and any number of distinct nonzero rows up to permutation of rows and columns.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A331719 extends FiniteSequence {

  private static final int COLUMNS = 5;
  private static final int BASE = (1 << (COLUMNS - 1)) + 1;

  private static int permute(final int mask, final int[] permutation) {
    int res = 0;
    for (int i = 0; i < COLUMNS; ++i) {
      if ((mask & (1 << i)) != 0) {
        res |= 1 << permutation[i];
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A331719() {
    super(0, FINITE, new int[0]);
    final long[] totals = new long[BASE];
    final int diagonal = A331127.index((1 << COLUMNS) - 1, 2, BASE);
    final long[] counts = new long[(BASE - 1) * diagonal + 1];
    // Burnside: a fixed set of rows must be a union of orbits.
    final IntegerPartition partitions = new IntegerPartition(COLUMNS);
    int[] cycles;
    while ((cycles = partitions.next()) != null) {
      final int[] permutation = new int[COLUMNS];
      int start = 0;
      for (final int length : cycles) {
        for (int i = 0; i < length; ++i) {
          permutation[start + i] = start + (i + 1) % length;
        }
        start += length;
      }
      Arrays.fill(counts, 0);
      counts[0] = 1;
      int top = 0;
      final boolean[] used = new boolean[1 << COLUMNS];
      for (int row = 1; row < used.length; ++row) {
        if (!used[row]) {
          int weight = 0;
          for (int s = row; !used[s]; s = permute(s, permutation)) {
            used[s] = true;
            weight += A331127.index(s, 2, BASE);
          }
          top += weight;
          for (int j = top; j >= weight; --j) {
            counts[j] += counts[j - weight];
          }
        }
      }
      final long mult = IntegerPartition.permCount(cycles).longValueExact();
      for (int n = 0; n < BASE; ++n) {
        totals[n] += mult * counts[diagonal * n];
      }
    }
    for (final long total : totals) {
      add(Z.valueOf(total).divide(Functions.FACTORIAL.z(COLUMNS)));
    }
  }
}
