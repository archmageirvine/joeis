package irvine.oeis.a301;

import java.util.BitSet;
import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A301512 Number of distinct hook length sets of partitions of n.
 * @author Gregory Morse
 */
public class A301512 extends Sequence0 {

  private final boolean mStrict;
  private int mN = -1;

  protected A301512(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A301512() {
    this(false);
  }

  /**
   * Hook lengths of a partition.
   * @param p nonempty partition in decreasing order
   * @return set of hook lengths
   */
  public static BitSet hookSet(final int[] p) {
    final int[] dual = IntegerPartition.dual(p);
    final BitSet hooks = new BitSet();
    for (int i = 0; i < p.length; ++i) {
      for (int j = 0; j < p[i]; ++j) {
        hooks.set(p[i] - j + dual[j] - i - 1);
      }
    }
    return hooks;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Set<BitSet> sets = new HashSet<>();
    if (mStrict) {
      final DistinctPartsPartition ip = new DistinctPartsPartition(mN);
      int[] p;
      while ((p = ip.next()) != null) {
        sets.add(hookSet(p));
      }
    } else {
      final IntegerPartition ip = new IntegerPartition(mN);
      int[] p;
      while ((p = ip.next()) != null) {
        sets.add(hookSet(p));
      }
    }
    return Z.valueOf(sets.size());
  }
}
