package irvine.oeis.a238;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A238884 Number of upper triangular partitions of n.
 * @author Gregory Morse
 */
public class A238884 extends Sequence1 {

  private final boolean mAnti;
  private int mN = 0;

  protected A238884(final boolean anti) {
    mAnti = anti;
  }

  /** Construct the sequence. */
  public A238884() {
    this(true);
  }

  @Override
  public Z next() {
    final Set<Long> seen = new HashSet<>();
    final IntegerPartition ip = new IntegerPartition(++mN);
    int[] p;
    while ((p = ip.next()) != null) {
      final int[] counts = new int[3];
      final int side = Math.max(p.length, p[0]);
      for (int i = 0; i < p.length; ++i) {
        final int col = mAnti ? side - 1 - i : i;
        counts[0] += Math.min(p[i], col);
        if (p[i] > col) {
          ++counts[1];
          counts[2] += p[i] - col - 1;
        }
      }
      Arrays.sort(counts);
      seen.add(counts[0] * (mN + 1L) + counts[1]);
    }
    return Z.valueOf(seen.size());
  }
}
