package irvine.oeis.a177;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A177028 Irregular table: row n contains values k (in descending order) for which n is a k-gonal number.
 * @author Gregory Morse
 */
public class A177028 extends Sequence3 {

  private long mN = 2;
  private List<Z> mRow = new ArrayList<>();
  private int mK;

  /**
   * Compute the polygonal orders.
   * @param n number to represent
   * @return orders, largest first
   */
  public static List<Z> row(final long n) {
    final List<Z> res = new ArrayList<>();
    for (long j = 2; j * (j + 1) / 2 <= n; ++j) {
      final long t = j * (j - 1) / 2;
      if ((n - j) % t == 0) {
        res.add(Z.valueOf(2 + (n - j) / t));
      }
    }
    return res;
  }

  @Override
  public Z next() {
    if (mK == mRow.size()) {
      mRow = row(++mN);
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
