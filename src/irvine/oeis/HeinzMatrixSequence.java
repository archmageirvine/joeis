package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Rectangular arrangements of the prime indices of n with prescribed line sums.
 * @author Gregory Morse
 */
public class HeinzMatrixSequence extends Sequence1 {

  private final boolean mRows;
  private long mN;

  /**
   * Construct the sequence.
   * @param rows require equal row sums as well as equal column sums
   */
  protected HeinzMatrixSequence(final boolean rows) {
    mRows = rows;
  }

  private static boolean equalSums(final int[] a, final int lines, final int startStep, final int step, final long target) {
    for (int i = 0; i < lines - 1; ++i) {
      long sum = 0;
      for (int j = 0; j < a.length / lines; ++j) {
        sum += a[i * startStep + j * step];
      }
      if (sum != target) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    final int[] parts = HeinzPartitionSequence.partition(++mN);
    if (parts.length == 0) {
      return Z.ONE;
    }
    final long sum = Arrays.stream(parts).asLongStream().sum();
    Z count = Z.ZERO;
    for (int cols = 1; cols <= parts.length; ++cols) {
      if (parts.length % cols == 0 && sum % cols == 0) {
        final int rows = parts.length / cols;
        if (!mRows || sum % rows == 0) {
          final Permutation perm = new Permutation(parts);
          int[] p;
          while ((p = perm.next()) != null) {
            if (equalSums(p, cols, 1, cols, sum / cols) && (!mRows || equalSums(p, rows, cols, 1, sum / rows))) {
              count = count.add(1);
            }
          }
        }
      }
    }
    return count;
  }
}
