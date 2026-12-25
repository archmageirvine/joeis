package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * A245824 Triangle read by rows: row n&gt;=1 contains in increasing order the Matula numbers of the rooted binary trees with n leaves.
 * @author Gregory Morse
 */
public class A245824 extends Sequence1 {

  private final List<List<Z>> mRows = new ArrayList<>(List.of(List.of(), List.of(Z.ONE)));
  private final Map<Z, Z> mPrimes = new HashMap<>();
  private Iterator<Z> mCurrent = mRows.get(1).iterator();

  @Override
  public Z next() {
    if (!mCurrent.hasNext()) {
      final int n = mRows.size();
      final TreeSet<Z> row = new TreeSet<>();
      for (int k = 1; k <= n / 2; ++k) {
        for (final Z a : mRows.get(k)) {
          final Z p = mPrimes.computeIfAbsent(a, Functions.PRIME::z);
          for (final Z b : mRows.get(n - k)) {
            row.add(p.multiply(mPrimes.computeIfAbsent(b, Functions.PRIME::z)));
          }
        }
      }
      mRows.add(new ArrayList<>(row));
      mCurrent = row.iterator();
    }
    return mCurrent.next();
  }
}
