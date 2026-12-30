package irvine.oeis.a068;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A068313 Number of (0,1)-matrices with sum of entries equal to n and no zero rows or columns, with weakly decreasing row sums and column sums.
 * @author Gregory Morse
 */
public class A068313 extends Sequence1 {

  private final Map<int[], Z[]> mCounts = new TreeMap<>(Arrays::compare);
  private int mN = 0;

  // Choose the next row by groups of equal column sums. The binomial
  // factor keeps the columns distinct even though the cache sorts them.
  private void select(final int[] cols, final int pos, final int[] left, final int used, final int size, final Z mult, final Z[] counts) {
    if (pos == cols.length) {
      if (size > 0) {
        final Z[] rest = count(Arrays.copyOf(left, used));
        counts[size] = counts[size].add(mult.multiply(rest[Math.min(size, used)]));
      }
      return;
    }
    final int d = cols[pos];
    int end = pos + 1;
    while (end < cols.length && cols[end] == d) {
      ++end;
    }
    final int len = end - pos;
    Arrays.fill(left, used, used + len, d);
    for (int k = 0; k <= len; ++k) {
      if (k > 0) {
        left[used + len - k] = d - 1;
      }
      select(cols, end, left, used + len - (d == 1 ? k : 0), size + k, k == 0 || k == len ? mult : mult.multiply(Binomial.binomial(len, k)), counts);
    }
  }

  // Entry k counts completions with all remaining row sums at most k.
  private Z[] count(final int[] cols) {
    final Z[] cached = mCounts.get(cols);
    if (cached != null) {
      return cached;
    }
    final Z[] counts = new Z[cols.length + 1];
    Arrays.fill(counts, Z.ZERO);
    if (cols.length == 0) {
      counts[0] = Z.ONE;
    } else {
      select(cols, 0, new int[cols.length], 0, 0, Z.ONE, counts);
      for (int k = 1; k < counts.length; ++k) {
        counts[k] = counts[k].add(counts[k - 1]);
      }
    }
    mCounts.put(cols, counts);
    return counts;
  }

  @Override
  public Z next() {
    final IntegerPartition ip = new IntegerPartition(++mN);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = ip.next()) != null) {
      sum = sum.add(count(p.clone())[p.length]);
    }
    return sum;
  }
}
