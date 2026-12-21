package irvine.oeis.a118;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A118457 Table of partitions of n into distinct parts, in Mathematica ordering.
 * @author Gregory Morse
 */
public class A118457 extends Sequence1 {

  private Iterator<int[]> mPartitions = Collections.emptyIterator();
  private int[] mParts = new int[0];
  private int mIndex = 0;
  private int mN = 0;

  @Override
  public Z next() {
    if (mIndex == mParts.length) {
      if (!mPartitions.hasNext()) {
        final DistinctPartsPartition gen = new DistinctPartsPartition(++mN);
        final List<int[]> row = new ArrayList<>();
        int[] p;
        while ((p = gen.next()) != null) {
          row.add(p);
        }
        row.sort((a, b) -> Arrays.compare(b, a));
        mPartitions = row.iterator();
      }
      mParts = mPartitions.next();
      mIndex = 0;
    }
    return Z.valueOf(mParts[mIndex++]);
  }

  /** Construct the sequence. */
  public A118457() {
    super();
  }
}
