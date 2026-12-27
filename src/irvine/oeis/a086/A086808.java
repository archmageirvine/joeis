package irvine.oeis.a086;

import java.util.Arrays;

import irvine.math.MemoryFunction2;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A086808 Sum of the entries in the character table of the alternating group A_n.
 * @author Gregory Morse
 */
public class A086808 extends Sequence1 {

  // Sum the Murnaghan-Nakayama recurrence over partitions with largest part
  // at most m. A rim hook moves a bead in the beta-set to an empty position.
  private static final class RowSum extends MemoryFunction2<Long, Z> {
    private final boolean mDistinctOdd;

    private RowSum(final boolean distinctOdd) {
      mDistinctOdd = distinctOdd;
    }

    @Override
    protected Z compute(final Long beta, final Long m) {
      if (beta == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (long beads = beta; beads != 0; beads &= beads - 1) {
        final long i = Long.lowestOneBit(beads);
        final int max = Math.min(m.intValue(), Long.numberOfTrailingZeros(i));
        boolean positive = true;
        for (int k = 1; k <= max; ++k) {
          final long j = i >>> k;
          if ((beta & j) != 0) {
            positive = !positive;
          } else if (!mDistinctOdd || (k & 1) != 0) {
            final long b = beta ^ i ^ j;
            sum = sum.signedAdd(positive, get(b >>> Long.numberOfTrailingZeros(~b), mDistinctOdd ? k - 1L : (long) k));
          }
        }
      }
      return sum;
    }
  }

  private final RowSum mAll = new RowSum(false);
  private final RowSum mSplit = new RowSum(true);
  private int mN = 0;

  // The column sum for S_n counts square roots: either a cycle has odd
  // length or it must be paired with another cycle of equal length.
  private Z roots(final int[] p) {
    Z prod = Z.ONE;
    for (int i = 0; i < p.length; ) {
      final int k = p[i++];
      Z a = Z.ONE;
      Z b = (k & 1) != 0 ? Z.ONE : Z.ZERO;
      int count = 0;
      while (i < p.length && p[i] == k) {
        final Z next = a.multiply(++count * k).add((k & 1) != 0 ? b : Z.ZERO);
        a = b;
        b = next;
        ++i;
      }
      prod = prod.multiply(b);
    }
    return prod;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    if (mN > Long.SIZE) {
      throw new UnsupportedOperationException();
    }
    final IntegerPartition part = new IntegerPartition(mN);
    int[] p;
    Z sum = Z.ZERO;
    while ((p = part.next()) != null) {
      if (((mN - p.length) & 1) == 0) {
        sum = sum.add(roots(p));
      }
      if (p[0] == p.length && Arrays.equals(p, IntegerPartition.dual(p))) {
        // Self-conjugate rows vanish on odd permutations and count twice
        // before division by 2. Split columns correspond to distinct odd
        // parts, each with a unique square root, in bijection with these rows.
        long beta = 0;
        for (int i = 0; i < p.length; ++i) {
          beta |= 1L << (p[i] + p.length - 1 - i);
        }
        sum = sum.add(1).add(mAll.get(beta, (long) mN)).add(mSplit.get(beta, (long) mN));
      }
    }
    return sum.divide2();
  }
}
