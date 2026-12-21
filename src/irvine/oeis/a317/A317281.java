package irvine.oeis.a317;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A317281 Number of permutations of [n] with exactly one increasing run of even length.
 * @author Gregory Morse
 */
public class A317281 extends AbstractSequence {

  private final int mRuns;
  private final List<Z[]> mDen = new ArrayList<>();
  private final List<Z[]> mPerm = new ArrayList<>();

  protected A317281(final int runs) {
    super(2 * runs);
    mRuns = runs;
    final Z[] one = new Z[runs + 1];
    Arrays.fill(one, Z.ZERO);
    one[0] = Z.ONE;
    mDen.add(one);
    mPerm.add(one);
  }

  /** Construct the sequence. */
  public A317281() {
    this(1);
  }

  // Mark even runs by y. By the run theorem the permutation e.g.f.
  // is the reciprocal of the exponential series with coefficients
  // [x^n] (1-x^2)/(1+x+(y-1)x^2), the inverse run-weight series.
  private void step() {
    final int n = mPerm.size();
    final Z[] den = new Z[mRuns + 1];
    final Z[] row = new Z[mRuns + 1];
    Arrays.fill(row, Z.ZERO);
    for (int k = 0; k <= mRuns; ++k) {
      den[k] = mDen.get(n - 1)[k].negate();
      if (n >= 2) {
        final Z[] prev = mDen.get(n - 2);
        den[k] = den[k].add(prev[k]).subtract(k == 0 ? Z.ZERO : prev[k - 1]);
      }
    }
    if (n == 2) {
      den[0] = den[0].subtract(1);
    }
    mDen.add(den);
    Z bin = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      bin = bin.multiply(n - j + 1).divide(j);
      final Z[] p = mPerm.get(n - j);
      final Z[] q = mDen.get(j);
      for (int k = 0; k <= Math.min(j / 2, mRuns); ++k) {
        final Z w = q[k].multiply(bin);
        for (int i = 0; i <= Math.min((n - j) / 2, mRuns - k); ++i) {
          row[i + k] = row[i + k].subtract(p[i].multiply(w));
        }
      }
    }
    mPerm.add(row);
  }

  @Override
  public Z next() {
    do {
      step();
    } while (mPerm.size() <= 2 * mRuns);
    return mPerm.get(mPerm.size() - 1)[mRuns];
  }
}
