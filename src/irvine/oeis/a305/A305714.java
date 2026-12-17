package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A305714 Number of finite sequences of positive integers of length n that are polydivisible and strictly pandigital.
 * @author Georg Fischer
 */
public class A305714 extends FiniteSequence {

  private int search(final int[] row, final int pos, final int used, final long value, final boolean flatten) {
    if (pos == row.length) {
      if (flatten) {
        for (final int d : row) {
          add(Z.valueOf(d));
        }
      }
      return 1;
    }
    int count = 0;
    for (int d = 1; d <= row.length; ++d) {
      final long next = 10 * value + d;
      if ((used & (1 << d)) == 0 && next % (pos + 1) == 0) {
        row[pos] = d;
        count += search(row, pos + 1, used | (1 << d), next, flatten);
      }
    }
    return count;
  }

  /**
   * Construct the sequence.
   * @param flatten emit the permutations instead of their counts
   */
  protected A305714(final boolean flatten) {
    super(flatten ? 1 : 0, FINITE, new Z[0]);
    for (int n = 0; n <= 10; ++n) {
      final int count = search(new int[n], 0, 0, 0, flatten);
      if (!flatten) {
        add(Z.valueOf(count));
      }
    }
  }

  /** Construct the sequence. */
  public A305714() {
    this(false);
  }
}
