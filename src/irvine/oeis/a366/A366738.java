package irvine.oeis.a366;

import java.util.BitSet;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A366738 Number of semi-sums of integer partitions of n.
 * @author Gregory Morse
 */
public class A366738 extends Sequence0 {

  private final boolean mStrict;
  private int mN = -1;

  protected A366738(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A366738() {
    this(false);
  }

  private static Z addSums(final Z sum, final int[] p) {
    final BitSet seen = new BitSet();
    for (int i = 1; i < p.length; ++i) {
      for (int j = 0; j < i; ++j) {
        seen.set(p[i] + p[j]);
      }
    }
    return sum.add(seen.cardinality());
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    return mStrict ? DistinctPartsPartition.iterate(mN, Z.ZERO, A366738::addSums) : IntegerPartition.iterate(mN, Z.ZERO, A366738::addSums);
  }
}
