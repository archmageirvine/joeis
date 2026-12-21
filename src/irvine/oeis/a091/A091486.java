package irvine.oeis.a091;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A091486 Number of unlabeled rooted 2,3 cacti (triangular cacti with bridges).
 * @author Gregory Morse
 */
public class A091486 extends EulerTransform {

  private final List<Z> mRooted = new ArrayList<>();
  private final List<Z> mSquare = new ArrayList<>();
  private final List<Z> mBranches = new ArrayList<>();
  private final boolean mFree;
  private final boolean mAsymmetric;

  /** Construct the sequence. */
  public A091486() {
    this(false, false);
  }

  /** Construct with optional removal of the root and restriction to asymmetric cacti. */
  protected A091486(final boolean free, final boolean asymmetric) {
    super(1, 1L);
    mFree = free;
    mAsymmetric = asymmetric;
    mRooted.add(Z.ZERO);
    mSquare.add(Z.ZERO);
    mBranches.add(Z.ZERO);
  }

  private Z diagonal(final int n) {
    final Z d = (n & 1) == 0 ? mRooted.get(n / 2) : Z.ZERO;
    return mAsymmetric ? d.negate() : d;
  }

  @Override
  protected Z advance() {
    // At a vertex attach a bridge or a triangle with an unordered pair of branches.
    final Z b = mRooted.get(mN).add(mSquare.get(mN).add(diagonal(mN)).divide2());
    mBranches.add(b);
    // For distinct branches replace 1/(1-t) by (1-t^2)/(1-t).
    return mAsymmetric && (mN & 1) == 0 ? b.subtract(mBranches.get(mN / 2)) : b;
  }

  private Z product(final List<Z> other, final int n) {
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mRooted.get(k).multiply(other.get(n - k)));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mRooted.size();
    final Z rooted = super.next();
    mRooted.add(rooted);
    final Z square = product(mRooted, n);
    mSquare.add(square);
    if (!mFree) {
      return rooted;
    }
    final Z triple = n % 3 == 0 ? mRooted.get(n / 3) : Z.ZERO;
    return rooted.subtract(square.subtract(diagonal(n)).divide2()).subtract(product(mSquare, n).subtract(triple).divide(3));
  }
}
