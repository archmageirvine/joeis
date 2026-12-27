package irvine.oeis.a321;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A321316 Number T(n,k) of permutations of [n] whose difference between the length of the longest increasing subsequence and the length of the longest decreasing subsequence equals k; triangle T(n,k), n &gt;= 1, 1-n &lt;= k &lt;= n-1, read by rows.
 * @author Gregory Morse
 */
public class A321316 extends BaseTriangle {

  private final List<Z[][]> mCounts = new ArrayList<>();

  /** Construct the sequence. */
  public A321316() {
    super(1, 1, 0, n -> 2 * n + 1);
    mCounts.add(new Z[][] {{Z.ONE}});
  }

  // Permutations with longest increasing and decreasing subsequences bounded by w and h.
  private Z bounded(final int n, final int w, final int h) {
    return mCounts.get(n)[Math.min(n, Math.min(w, h))][Math.min(n, Math.max(w, h))];
  }

  // By RSK, sum the squared tableau dimensions over shapes fitting the rectangle.
  // For fixed w+h the g.f. with coefficients bounded(n,w,h)/(n!)^2, multiplied by
  // z^binomial(h,2), is the order-h Hankel determinant of the moments of z^j/(j!)^2
  // on 0 <= j < w+h (Cauchy-Binet). The Toda identity D(h+1)D(h-1) =
  // D(h) theta^2 D(h) - (theta D(h))^2, theta = z d/dz, gives the recurrence below.
  private void advance() {
    final int n = mCounts.size();
    final Z[] a = new Z[n];
    final Z[] b = new Z[(n + 1) / 2];
    Z bin = Z.ONE;
    for (int i = 0; i < n; ++i) {
      a[i] = bin.square();
      final Z next = bin.multiply(n - 1 - i).divide(i + 1);
      if (i + 1 < b.length) {
        b[i + 1] = bin.subtract(next).square();
      }
      bin = next;
    }
    final Z[][] counts = new Z[n + 1][n + 1];
    for (int h = 0; h <= n; ++h) {
      for (int w = h; w <= n; ++w) {
        Z sum = Z.ZERO;
        if ((long) w * h >= n) {
          for (int i = 0; i < n; ++i) {
            sum = sum.add(a[i].multiply(bounded(i, w + 1, h - 1)).multiply(bounded(n - 1 - i, w - 1, h + 1)));
          }
          for (int i = 1; i < b.length; ++i) {
            sum = sum.subtract(b[i].multiply(bounded(i, w, h)).multiply(bounded(n - i, w, h)));
          }
        }
        counts[h][w] = sum;
      }
    }
    mCounts.add(counts);
  }

  Z count(final int n, final int w, final int h) {
    while (mCounts.size() <= n) {
      advance();
    }
    return bounded(n, w, h).subtract(bounded(n, w - 1, h)).subtract(bounded(n, w, h - 1)).add(bounded(n, w - 1, h - 1));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int d = Math.abs(k - n + 1);
    Z sum = Z.ZERO;
    for (int h = 1; 2 * h + d <= n + 1; ++h) {
      sum = sum.add(count(n, h + d, h));
    }
    return sum;
  }
}
