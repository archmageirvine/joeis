package irvine.oeis.recur;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Proper colorings of partition stars in reverse partition order within each row.
 * @author Gregory Morse
 */
public class PartitionStarColorings extends Sequence0 {

  private final int mColors;
  private final Deque<Z> mRow = new ArrayDeque<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param colors number of colors
   */
  protected PartitionStarColorings(final int colors) {
    mColors = colors;
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final IntegerPartition partitions = new IntegerPartition(++mN);
      int[] p;
      while ((p = partitions.next()) != null) {
        Z count = Z.valueOf(mColors);
        for (int j = 0; j < p.length;) {
          int end = j + 1;
          while (end < p.length && p[end] == p[j]) {
            ++end;
          }
          final int multiplicity = end - j;
          count = count.multiply(Binomial.binomial(Z.valueOf(mColors - 1).pow(p[j]).add(multiplicity - 1), multiplicity));
          j = end;
        }
        mRow.addFirst(count);
      }
    }
    return mRow.removeFirst();
  }
}
