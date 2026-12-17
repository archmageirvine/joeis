package irvine.oeis.a244;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A244295 Number of standard Young tableaux with n cells such that the lengths of the first and the last row differ by 1.
 * @author Gregory Morse
 */
public class A244295 extends AbstractSequence {

  private final int[] mX;
  private final List<Z[]> mBinomial = new ArrayList<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param d difference of the first and last row lengths
   */
  protected A244295(final int d) {
    super(d + 2);
    mN = d + 1;
    mX = new int[d];
    mBinomial.add(new Z[] {Z.ONE});
  }

  /** Construct the sequence. */
  public A244295() {
    this(1);
  }

  // The same small binomial coefficients occur in many different shapes.
  private Z binomial(final int n, final int k) {
    while (mBinomial.size() <= n) {
      final int j = mBinomial.size();
      final Z[] prev = mBinomial.get(j - 1);
      final Z[] row = new Z[j + 1];
      row[0] = Z.ONE;
      row[j] = Z.ONE;
      for (int i = 1; i < j; ++i) {
        row[i] = prev[i].add(prev[i - 1]);
      }
      mBinomial.add(row);
    }
    return mBinomial.get(n)[k];
  }

  // Choose the shifted short columns in increasing order. Weight by
  // their Vandermonde and multinomial, and the differences from full columns.
  private Z sum(final int i, final int left, final int limit, final Z[] weight) {
    final int r = mX.length - i;
    final int lo = Math.max(i == 0 ? 1 : mX[i - 1] + 1, left - (r - 1) * limit + (r - 1) * (r - 2) / 2);
    final int hi = Math.min(limit - r + 1, (left - r * (r - 1) / 2) / r);
    Z total = Z.ZERO;
    for (int x = lo; x <= hi; ++x) {
      mX[i] = x;
      Z term = weight[x];
      for (int j = 0; j < i; ++j) {
        term = term.multiply(x - mX[j]);
      }
      if (r > 1) {
        term = term.multiply(binomial(left, x)).multiply(sum(i + 1, left - x, limit, weight));
      }
      total = total.add(term);
    }
    return total;
  }

  @Override
  public Z next() {
    ++mN;
    final int d = mX.length;
    final Z f = Functions.FACTORIAL.z(mN);
    Z total = Z.ZERO;
    // With h rows there are b full columns and d shorter columns.
    // In the hook formula the shifted full heights are h+d,...,h+d+b-1.
    for (int h = 2; h <= mN - d; ++h) {
      final int limit = h + d - 2;
      final Z[] weight = new Z[limit + 1];
      Arrays.fill(weight, Z.ONE);
      Z denom = Z.ONE;
      for (int b = 1; b * h <= mN - d; ++b) {
        final int y = h + d + b - 1;
        denom = denom.multiply(Functions.FACTORIAL.z(y).divide(Functions.FACTORIAL.z(b - 1)));
        for (int x = 1; x <= limit; ++x) {
          weight[x] = weight[x].multiply(y - x);
        }
        final int cells = mN - b * h;
        if (cells <= d * (h - 1)) {
          final int s = cells + d * (d - 1) / 2;
          total = total.add(sum(0, s, limit, weight).multiply(f).divide(denom.multiply(Functions.FACTORIAL.z(s))));
        }
      }
    }
    return total;
  }
}
