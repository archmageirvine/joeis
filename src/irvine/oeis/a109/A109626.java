package irvine.oeis.a109;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A109626 Consider the array T(n,m) where the n-th row is the sequence of integer coefficients of A(x), where 1&lt;=a(n)&lt;=n, such that A(x)^(1/n) consists entirely of integer coefficients and where m is the (m+1)-th coefficient. This is the antidiagonal read from lower left to upper right.
 * @author Gregory Morse
 */
public class A109626 extends UpperLeftTriangle {

  private static final class Row {
    private final int mExponent;
    private final List<Z> mPower = new ArrayList<>();
    private final List<Z> mRoot = new ArrayList<>();

    Row(final int exponent) {
      mExponent = exponent;
      mPower.add(Z.ONE);
      mRoot.add(Z.ONE);
    }

    private Z coeff(final int degree) {
      while (mPower.size() <= degree) {
        final int k = mPower.size();
        Z sum = Z.ZERO;
        // Compare the coefficients of A'R = m A R' for A = R^m.
        for (int j = 1; j < k; ++j) {
          sum = sum.add(mRoot.get(j).multiply(mPower.get(k - j)).multiply((mExponent + 1L) * j - k));
        }
        final Z known = sum.divide(k);
        final Z coefficient = known.subtract(1).mod(Z.valueOf(mExponent)).add(1);
        mPower.add(coefficient);
        mRoot.add(coefficient.subtract(known).divide(mExponent));
      }
      return mPower.get(degree);
    }
  }

  private final Map<Integer, Row> mRows = new HashMap<>();

  /** Construct the sequence. */
  public A109626() {
    super(1, 1, 1, 1);
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    return mRows.computeIfAbsent(i, Row::new).coeff(j - 1);
  }
}
