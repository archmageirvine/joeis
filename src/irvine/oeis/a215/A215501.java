package irvine.oeis.a215;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a056.A056239;

/**
 * A215501 Inverse of permutation in A215366.
 * @author Gregory Morse
 */
public class A215501 extends Sequence1 {

  private final A056239 mWeight = new A056239();
  private final ArrayList<Z> mStart = new ArrayList<>();
  private final Map<Integer, Z> mCounts = new HashMap<>();

  @Override
  public Z next() {
    // All smaller Heinz numbers of the same weight precede this entry in its row.
    final int n = mWeight.next().intValueExact();
    while (mStart.size() <= n) {
      final int k = mStart.size();
      mStart.add(k == 0 ? Z.ZERO : mStart.get(k - 1).add(Functions.PARTITIONS.z(k - 1)));
    }
    return mStart.get(n).add(mCounts.merge(n, Z.ONE, Z::add));
  }
}
