package irvine.oeis.a005;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A005976 Number of unlabeled connected interval graphs with n nodes.
 * @author Gregory Morse
 */
public class A005976 extends Sequence1 {

  // Hanlon, Counting interval graphs, Theorems 3 and 5.
  private final boolean mIdentity;
  private final boolean mConnected;
  private final List<Z> mAll = new ArrayList<>();
  private final List<Z> mInverse = new ArrayList<>();
  private final List<Z> mF = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mC = new ArrayList<>();
  private final List<Z[]> mProducts = new ArrayList<>();
  private final List<Z[]> mFactors = new ArrayList<>();
  private final List<Z[]> mMirror = new ArrayList<>();
  private final List<Z> mSymmetric = new ArrayList<>();
  private final List<Z> mReciprocal = new ArrayList<>();
  private final List<Z> mFlip = new ArrayList<>();
  private Z mUniversal = Z.ZERO;
  private Z mPlain = Z.ZERO;
  private Z mCentral = Z.ZERO;

  protected A005976(final boolean identity, final boolean connected) {
    mIdentity = identity;
    mConnected = connected;
    mAll.add(Z.ONE);
    mInverse.add(Z.ONE);
    mF.add(Z.ZERO);
    mLog.add(Z.ZERO);
    mC.add(Z.ZERO);
    mProducts.add(new Z[0]);
    mFactors.add(new Z[] {Z.ONE});
    mMirror.add(new Z[] {Z.ONE});
    mSymmetric.add(Z.ONE);
    mReciprocal.add(Z.ONE);
    mFlip.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A005976() {
    this(false, true);
  }

  // Let r = 1-x (or 1/(1+x) for identity graphs). Invert the
  // ordered scheme series A-1 = F + F^2 sum_k prod_{i=1..k}(1+F-r^i).
  private Z products(final int n) {
    final Z[] row = new Z[n - 1];
    Z total = Z.ZERO;
    for (int k = 0; k < row.length; ++k) {
      Z sum = Z.ZERO;
      for (int j = 1; j < n - k; ++j) {
        final Z prev = k == 0 ? mF.get(n - j) : mProducts.get(n - j)[k - 1];
        final Z r = k == 0 ? Z.ZERO : Binomial.binomial(mIdentity ? k + j - 1 : k, j);
        sum = sum.add(prev.multiply(mF.get(j).signedAdd((j & 1) != 0, r)));
      }
      row[k] = sum;
      total = total.add(sum);
    }
    mProducts.add(row);
    return total;
  }

  // Diagonal d stores [x^j](1+F)/r^(d-j), 0 <= j <= d.
  private void factors(final int d) {
    final Z[] row = new Z[d + 1];
    row[0] = Z.ONE;
    row[d] = mF.get(d);
    for (int j = 1; j < d; ++j) {
      row[j] = mFactors.get(d - 1)[j].add(mFactors.get(mIdentity ? d - 2 : d - 1)[j - 1]);
    }
    mFactors.add(row);
  }

  // Pair the rows of a reflected triangular interval matrix from the
  // outside in. Each new pair contributes ((1+F)/r^k - 1)(x^2)/r(x).
  // Store the products before the last division by r in the identity case.
  private Z mirror(final int n) {
    if ((n & 1) == 0) {
      factors(n / 2);
    }
    final Z[] row = new Z[n / 2 + 1];
    row[0] = Z.ZERO;
    Z total = Z.ZERO;
    for (int k = 1; k < row.length; ++k) {
      Z sum = Z.ZERO;
      for (int j = 1; j <= row.length - k; ++j) {
        final int i = n - 2 * j;
        Z prev = mMirror.get(i)[k - 1];
        if (mIdentity && k > 1 && i > 2 * (k - 1)) {
          prev = prev.add(mMirror.get(i - 1)[k - 1]);
        }
        sum = sum.add(prev.multiply(mFactors.get(j + k - 1)[j]));
      }
      final Z last = n > 2 * k ? mMirror.get(n - 1)[k] : Z.ZERO;
      row[k] = mIdentity ? sum : sum.add(last);
      total = total.add(sum).add(last);
    }
    mMirror.add(row);
    mSymmetric.add(total);
    Z inverse = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      inverse = inverse.subtract(mSymmetric.get(j).multiply(mReciprocal.get(n - j)));
    }
    mReciprocal.add(inverse);
    // Remove the optional central component before substituting A.
    mCentral = n == 1 ? Z.ZERO : mReciprocal.get(n - 1).subtract(mIdentity ? mCentral : Z.ZERO);
    mFlip.add(mCentral.subtract(inverse).add((n & 1) == 0 ? mInverse.get(n / 2) : Z.ZERO));
    Z flip = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      flip = flip.add(mFlip.get(j).multiply(mAll.get(n - j)));
    }
    return flip;
  }

  @Override
  public Z next() {
    final int n = mAll.size();
    final Z prod = products(n);
    final Z prev = n == 1 ? Z.ZERO : mAll.get(n - 1).subtract(mF.get(n - 1));
    mPlain = prod.subtract(mIdentity ? mPlain : prev);
    mUniversal = mAll.get(n - 1).subtract(mIdentity ? mUniversal : Z.ZERO);
    // The ordered contribution is 2-A-1/A+r*(A-1-F).
    Z cross = Z.ZERO;
    Z sum = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      cross = cross.add(mAll.get(j).multiply(mInverse.get(n - j)));
      sum = sum.add(mLog.get(j).multiply(mAll.get(n - j)));
    }
    final Z connected = mUniversal.add(mPlain.add(cross).signedAdd(!mIdentity, mirror(n)).divide2());
    mC.add(connected);
    // Euler transform, with distinct components for identity graphs.
    Z log = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      if (n % k == 0) {
        log = log.signedAdd(!mIdentity || (k & 1) != 0, mC.get(n / k).multiply(n / k));
      }
    }
    mLog.add(log);
    final Z all = sum.add(log).divide(n);
    mAll.add(all);
    mInverse.add(all.add(cross).negate());
    mF.add(all.subtract(prod));
    return mConnected ? connected : all;
  }
}
