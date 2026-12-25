package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A325512 Number of distinct nonzero numbers of partitions of n counted by length.
 * @author Gregory Morse
 */
public class A325512 extends Sequence0 {

  private final A008284 mTable = new A008284();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Set<Z> counts = new HashSet<>();
    for (long k = 1; k <= mN; ++k) {
      counts.add(mTable.get(mN, k));
    }
    return Z.valueOf(counts.size());
  }
}
