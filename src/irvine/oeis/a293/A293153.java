package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A293153 Number of linear extensions of a certain poset C^bar_n.
 * @author Gregory Morse
 */
public class A293153 extends Sequence0 {

  // Group extensions by the zero-based position of the first b.
  private Z[] mCounts;

  @Override
  public Z next() {
    if (mCounts == null) {
      mCounts = new Z[] {Z.ONE};
      return Z.ONE;
    }
    final Z[] next = new Z[mCounts.length + 1];
    Z suffix = Z.ZERO;
    for (int k = mCounts.length - 1; k >= 0; --k) {
      // Insert a new a before every old b, then a new b anywhere.
      final Z ways = mCounts[k].multiply(k + 1);
      next[k + 1] = suffix.add(ways.multiply(2L * mCounts.length - k - 1));
      suffix = suffix.add(ways);
    }
    next[0] = suffix;
    mCounts = next;
    return suffix.multiply(2L * (mCounts.length - 1));
  }
}
