package irvine.oeis.a325;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A325537 Irregular triangle whose rows are the sorted combined parts of all strict integer partitions of n.
 * @author Gregory Morse
 */
public class A325537 extends Sequence1 {

  private final Queue<Z> mRow = new ArrayDeque<>();
  private final boolean mRange;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param range use the range instead of all parts
   */
  protected A325537(final boolean range) {
    mRange = range;
  }

  /** Construct the sequence. */
  public A325537() {
    this(false);
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      final List<Z> values = new ArrayList<>();
      final DistinctPartsPartition ip = new DistinctPartsPartition(++mN);
      int[] p;
      while ((p = ip.next()) != null) {
        if (mRange) {
          values.add(Z.valueOf(p[0] - p[p.length - 1]));
        } else {
          for (final int part : p) {
            values.add(Z.valueOf(part));
          }
        }
      }
      Collections.sort(values);
      mRow.addAll(values);
    }
    return mRow.remove();
  }
}
