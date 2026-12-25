package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Counts integers whose digit median satisfies a specified condition.
 * @author Gregory Morse
 */
public class DigitMedianCounts extends Sequence1 {

  private final boolean mRoot;
  private final int mModulus;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param root require the digital root, otherwise require an occurring digit
   */
  protected DigitMedianCounts(final boolean root) {
    mRoot = root;
    mModulus = root ? 9 : 1;
  }

  private Z[][] residues(final int low, final int high, final int n) {
    final Z[][] rows = new Z[n + 1][mModulus];
    Arrays.fill(rows[0], Z.ZERO);
    rows[0][0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      Arrays.fill(rows[k], Z.ZERO);
      for (int r = 0; r < mModulus; ++r) {
        for (int j = low; j <= high; ++j) {
          final int t = (r + j) % mModulus;
          rows[k][t] = rows[k][t].add(rows[k - 1][r]);
        }
      }
    }
    return rows;
  }

  private Z match(final Z[] a, final Z[] b, final int target) {
    Z result = Z.ZERO;
    for (int k = 0; k < mModulus; ++k) {
      result = result.add(a[k].multiply(b[Math.floorMod(target - k, mModulus)]));
    }
    return result;
  }

  private Z sameMiddle(final int d, final int limit) {
    final Z[][] low = residues(0, d - 1, limit);
    final Z[][] high = residues(d + 1, 9, limit);
    Z total = Z.ZERO;
    for (int l = 0; l <= limit; ++l) {
      for (int h = 0; h <= limit; ++h) {
        final int e = mN - l - h;
        final int target = d * (1 - e);
        final Z chooseHigh = Binomial.binomial(mN - l, h);
        final Z full = match(low[l], high[h], target).multiply(Binomial.binomial(mN, l)).multiply(chooseHigh);
        total = total.add(full);
        if (d == 0) {
          total = total.subtract(match(low[l], high[h], target)
            .multiply(Binomial.binomial(mN - 1, l)).multiply(Binomial.binomial(mN - l - 1, h)));
        } else if (l > 0) {
          total = total.subtract(match(low[l - 1], high[h], target)
            .multiply(Binomial.binomial(mN - 1, l - 1)).multiply(chooseHigh));
        }
      }
    }
    return total;
  }

  private static Z[] subtract(final Z[] a, final Z[] b) {
    final Z[] out = new Z[a.length];
    for (int j = 0; j < a.length; ++j) {
      out[j] = a[j].subtract(b[j]);
    }
    return out;
  }

  private Z distinctMiddle(final int a, final int b, final int h) {
    final int d = (a + b) / 2;
    final Z[][] low = residues(0, a, h);
    final Z[][] noA = residues(0, a - 1, h);
    final Z[] high = subtract(residues(b, 9, h)[h], residues(b + 1, 9, h)[h]);
    final Z full = match(subtract(low[h], noA[h]), high, d).multiply(Binomial.binomial(mN, h));
    final Z[] leadZero = a == 0 ? low[h - 1] : subtract(low[h - 1], noA[h - 1]);
    return full.subtract(match(leadZero, high, d).multiply(Binomial.binomial(mN - 1, h - 1)));
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.TEN;
    }
    if (!mRoot && (mN & 1) != 0) {
      return Z.TEN.pow(mN - 1).multiply(9);
    }
    Z total = Z.ZERO;
    final int limit = (mN - 1) / 2;
    for (int d = mRoot ? 1 : 0; d <= 9; ++d) {
      total = total.add(sameMiddle(d, limit));
    }
    if (mRoot && (mN & 1) == 0) {
      for (int a = 0; a <= 7; ++a) {
        for (int b = a + 2; b <= 9; b += 2) {
          total = total.add(distinctMiddle(a, b, mN / 2));
        }
      }
    }
    return total;
  }
}
