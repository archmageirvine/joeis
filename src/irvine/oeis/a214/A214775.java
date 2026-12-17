package irvine.oeis.a214;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A214775 Number T(n,k) of solid standard Young tableaux of shape [[n,k],[n-k]]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A214775 extends Sequence0 {

  private int mN = 0;
  private int mK = 0;
  private Z[][] mRow = {{Z.ONE}};

  // F(a,b,c) counts the shape [[a,b],[c]]. For a >= max(b,c), removing
  // the largest label gives F(a,b,c)-F(a-1,b,c) = F(a,b-1,c)+F(a,b,c-1).
  // Store F as a polynomial in t = a - max(b,c) in the binomial basis.
  private void accumulate(final Z[] row, final Z[] parent, final boolean shift) {
    for (int j = 0; j < parent.length; ++j) {
      // If the maximum decreased, the parent's argument is t+1.
      final Z c = shift && j + 1 < parent.length ? parent[j].add(parent[j + 1]) : parent[j];
      // Summing binomial(t,j) from 0 to t gives binomial(t+1,j+1).
      row[j] = row[j].add(c);
      row[j + 1] = row[j + 1].add(c);
    }
  }

  private void advance() {
    ++mN;
    mK = 0;
    final Z[][] next = new Z[mN + 1][];
    for (int b = 0; b <= mN / 2; ++b) {
      final int c = mN - b;
      final Z[] row = new Z[mN + 1];
      Arrays.fill(row, Z.ZERO);
      if (b > 0) {
        accumulate(row, mRow[b - 1], false);
      }
      accumulate(row, mRow[b], c > b);
      next[b] = row;
      next[c] = row;
    }
    mRow = next;
  }

  /**
   * Height of the common column.
   * @param b first arm
   * @param c second arm
   * @return height
   */
  protected long height(final int b, final int c) {
    return (long) b + c;
  }

  @Override
  public Z next() {
    if (mK > mN) {
      advance();
    }
    final int b = mK++;
    final int c = mN - b;
    final long t = height(b, c) - Math.max(b, c);
    Z sum = Z.ZERO;
    Z choose = Z.ONE;
    for (int j = 0; j <= mN && j <= t; ++j) {
      sum = sum.add(mRow[b][j].multiply(choose));
      choose = choose.multiply(t - j).divide(j + 1);
    }
    return sum;
  }
}
