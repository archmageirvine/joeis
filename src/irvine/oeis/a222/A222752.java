package irvine.oeis.a222;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A222752 Irregular array of odd numbers T(n,k) such that the difference between the number of halving and tripling steps in the Collatz (3x+1) iteration is n.
 * @author Gregory Morse
 */
public class A222752 extends Sequence0 {

  private final List<Z> mRow = new ArrayList<>();
  private int mN = -1;
  private int mK;

  private static void collect(final List<Z> row, final Z y, final int remaining) {
    if (remaining == 0) {
      row.add(y);
    }
    // Reverse x -> (3x+1)/2^h. The cost is h-1; a zero-cost edge
    // strictly decreases y, and the edge from 1 to itself is excluded.
    Z v = y;
    for (int h = 1; h <= remaining + 1; ++h) {
      v = v.multiply2();
      if (v.mod(3) == 1 && !v.equals(Z.FOUR)) {
        collect(row, v.subtract(1).divide(3), remaining + 1 - h);
      }
    }
  }

  static void oddStarts(final List<Z> row, final int n) {
    collect(row, Z.ONE, n);
  }

  protected void fill(final List<Z> row, final int n) {
    oddStarts(row, n);
  }

  @Override
  public Z next() {
    while (mK == mRow.size()) {
      mRow.clear();
      fill(mRow, ++mN);
      Collections.sort(mRow);
      mK = 0;
    }
    return mRow.get(mK++);
  }
}
