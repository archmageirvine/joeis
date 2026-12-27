package irvine.oeis.a101;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A101189 G.f. A(x) is defined as the limit A(x) = lim_{n-&gt;oo} F(n)^(1/2^(n-1)) where F(n) is defined by F(n) = F(n-1)^2 + (2*x)^(2^n-1) for n &gt;= 1 with F(0) = 1.
 * @author Gregory Morse
 */
public class A101189 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mBase;
  private final int mRoot;
  private final ArrayList<Z> mA = new ArrayList<>();
  private Polynomial<Z> mF = RING.one();
  private long mDegree = 1;
  private long mPower = 0;

  protected A101189(final int base, final int root) {
    mBase = base;
    mRoot = root;
  }

  /** Construct the sequence. */
  public A101189() {
    this(2, 1);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      return Z.ONE;
    }
    // A new iterate first affects the coefficient at its leading degree.
    if (n == mDegree) {
      mF = RING.add(RING.pow(mF, mBase, n), RING.monomial(Z.valueOf(mBase * mRoot).pow(n), n));
      mDegree = mBase * mDegree + 1;
      mPower = mPower == 0 ? mRoot : mPower * mBase;
    }
    // Extract the root from mPower * F * A' = F' * A.
    Z sum = Z.ZERO;
    for (int j = 1; j <= mF.degree(); ++j) {
      sum = sum.add(mF.coeff(j).multiply(mA.get(n - j)).multiply(j - mPower * (n - j)));
    }
    final Z a = sum.divide(mPower * n);
    mA.add(a);
    // For the square and fourth roots, undo the extra 2^popcount(n) from scaling x.
    return mRoot == 1 ? a : a.divide(Z.ONE.shiftLeft(Integer.bitCount(n)));
  }
}
