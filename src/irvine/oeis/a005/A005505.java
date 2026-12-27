package irvine.oeis.a005;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a146.A146305;

/**
 * A005505 Number of unrooted triangulations with reflection symmetry of a quadrilateral with n internal nodes.
 * @author Gregory Morse
 */
public class A005505 extends Sequence0 {

  private final A146305 mRooted = new A146305();
  private final Polynomial<Z> mT = Polynomial.create(Z.ONE);
  private final Polynomial<Z> mA = Polynomial.create(Z.ONE);
  private final Polynomial<Z> mB = Polynomial.create(Z.ONE);
  private final Polynomial<Z> mD = Polynomial.create(Z.ZERO);
  private final Polynomial<Z> mW = Polynomial.create(Z.ONE);
  private final Polynomial<Z> mPentagon = Polynomial.create(Z.ONE);
  private final int mSides;
  private int mN = -1;

  protected A005505(final int sides) {
    mSides = sides;
    mA.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A005505() {
    this(4);
  }

  private Z product(final Polynomial<Z> a, final Polynomial<Z> b, final int n) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(a.coeff(k).multiply(b.coeff(n - k)));
    }
    return sum;
  }

  // Fold a reflection-fixed triangulation along its axis, splitting
  // at diameters. Write T for rooted triangles counted by pairs of
  // internal vertices. For the unsplit half-disks the boundary series
  // satisfy A = 1+xW, W = A+x(B-TA)+x^2 AB,
  // D = B-A^2+x^2 TB-x^3 B^2, B = A(W-D)+x^2 B^2.
  private void extend(final int n) {
    mT.add((n & 1) == 0 ? mRooted.brownD(n / 2, 0) : Z.ZERO);
    final Z w = mA.coeff(n).add(mB.coeff(n - 1)).subtract(product(mT, mA, n - 1)).add(product(mA, mB, n - 2));
    mW.add(w);
    mA.add(w);
    final Z d = product(mT, mB, n - 2).subtract(product(mA, mA, n)).subtract(product(mB, mB, n - 3));
    final Z b = product(mA, mW, n).subtract(d).subtract(product(mA, mD, n)).add(product(mB, mB, n - 2)).divide2();
    mB.add(b);
    mD.add(b.add(d));
    mPentagon.add(b.add(product(mA, mB, n - 1)));
  }

  @Override
  public Z next() {
    final int n = ++mN;
    extend(n + 1);
    // Average over the vertex and edge axes for even boundary size.
    if (mSides == 4) {
      return mW.coeff(n).add(product(mA, mA, n)).add(n == 0 ? Z.ZERO : mB.coeff(n - 1)).divide2();
    } else if (mSides == 5) {
      return mPentagon.coeff(n);
    }
    return mB.coeff(n + 1).subtract(mT.coeff(n + 1)).add(product(mA, mPentagon, n)).add(product(mA, mB, n))
      .add(mD.coeff(n + 1)).add(product(mB, mB, n - 2)).divide2();
  }
}
