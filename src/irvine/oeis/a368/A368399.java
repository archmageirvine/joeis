package irvine.oeis.a368;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ChristmasTreePattern;

/**
 * A368399 Irregular triangle read by rows: row n lists the indices of rows of the Christmas tree pattern (A367508) of order n, sorted by row length and, in case of ties, by row index.
 * @author Gregory Morse
 */
public class A368399 extends Sequence1 {

  private final ChristmasTreePattern mPattern = new ChristmasTreePattern();
  private final Queue<Z> mPending = new ArrayDeque<>();
  private int mN = 0;

  @Override
  public Z next() {
    if (mPending.isEmpty()) {
      final int rows = Binomial.binomial(++mN, mN / 2).intValueExact();
      final TreeMap<Integer, List<Z>> lengths = new TreeMap<>();
      for (int k = 1; k <= rows; ++k) {
        lengths.computeIfAbsent(mPattern.nextRow().length, key -> new ArrayList<>()).add(Z.valueOf(k));
      }
      lengths.values().forEach(mPending::addAll);
    }
    return mPending.remove();
  }
}
