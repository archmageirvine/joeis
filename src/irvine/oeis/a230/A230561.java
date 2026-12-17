package irvine.oeis.a230;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A230561 Smallest number that is the sum of two positive n-th powers in &gt;= n ways.
 * @author Georg Fischer, Gregory Morse
 */
public class A230561 extends AbstractSequence {

  private final int mParts;
  private final int mWays;
  private int mN;

  // A zero target means at least n representations.
  protected A230561(final int offset, final int parts, final int ways) {
    super(offset);
    mN = offset - 1;
    mParts = parts;
    mWays = ways;
  }

  /** Construct the sequence. */
  public A230561() {
    this(1, 2, 0);
  }

  private void count(final TreeMap<Z, Integer> counts, final ArrayList<Z> powers, final int limit, final int left, final Z sum) {
    for (int k = 0; k < limit; ++k) {
      final Z next = sum.add(powers.get(k));
      if (left == 1) {
        counts.merge(next, 1, Integer::sum);
      } else {
        count(counts, powers, k + 1, left - 1, next);
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    final TreeMap<Z, Integer> counts = new TreeMap<>();
    final ArrayList<Z> powers = new ArrayList<>();
    while (true) {
      final Z power = Z.valueOf(powers.size() + 1L).pow(mN);
      // All representations below this power have already been counted.
      while (!counts.isEmpty() && counts.firstKey().compareTo(power) < 0) {
        final Map.Entry<Z, Integer> e = counts.pollFirstEntry();
        if (mWays == 0 ? e.getValue() >= mN : e.getValue() == mWays) {
          return e.getKey();
        }
      }
      powers.add(power);
      count(counts, powers, powers.size(), mParts - 1, power);
    }
  }
}
