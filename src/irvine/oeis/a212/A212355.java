package irvine.oeis.a212;

import irvine.math.Comparators;
import irvine.math.group.DihedralGroup;
import irvine.math.partition.IntegerPartition;
import irvine.math.polynomial.CycleIndex;
import irvine.math.polynomial.MultivariateMonomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.TreeSet;

/**
 * A212355 Coefficients for the cycle index polynomial for the dihedral group D_n multiplied by 2n, n&gt;=1, read as partition polynomial.
 * @author Gregory Morse
 */
public class A212355 extends Sequence1 {

  private int mN = 0;
  private final TreeSet<int[]> mPartitions = new TreeSet<>(Comparators.ABRAHAM_STEGUN);
  private CycleIndex mCycleIndex;

  /** Construct the sequence. */
  public A212355() {
    super();
  }

  @Override
  public Z next() {
    if (mPartitions.isEmpty()) {
      final IntegerPartition partitions = new IntegerPartition(++mN);
      int[] part;
      while ((part = partitions.next()) != null) {
        mPartitions.add(part);
      }
      mCycleIndex = DihedralGroup.cycleIndex(mN);
    }
    final MultivariateMonomial term = new MultivariateMonomial();
    for (final int part : mPartitions.pollFirst()) {
      term.add(part, 1);
    }
    final MultivariateMonomial match = mCycleIndex.get(term.termKey());
    return match == null ? Z.ZERO : match.getCoefficient().multiply(2L * mN).toZ();
  }
}
