package irvine.oeis.a285;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A285165 Triangle read by rows: T(n,k) is the number of c-nets with n-k inner vertices and k outer vertices, 3 &lt;= n, 2 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A285165 extends Triangle {

  // The numerator in equation (8) of Bodirsky, Groepl, Johannsen and Kang.
  // Each triple is a t-degree, u-degree and coefficient. The leading part
  // (2*t-u)*C - 2*t*B + u is handled separately, with B=C(t,0).
  private static final int[][] CC = {{1, 1, 2}, {2, 1, 2}, {1, 2, 2}, {2, 2, 2}};
  private static final int[][] BB = {{2, 0, 4}, {3, 0, 4}, {2, 1, 4}, {3, 1, 4}};
  private static final int[][] CB = {{2, 0, -4}, {3, 0, -4}, {1, 1, -2}, {2, 1, -6}, {3, 1, -4}, {1, 2, -2}, {2, 2, -2}};
  private static final int[][] C = {{2, 0, 2}, {3, 0, 4}, {1, 1, 1}, {3, 1, 4}, {0, 2, 1}, {1, 2, 1}, {2, 2, -2}};
  private static final int[][] B = {{2, 0, -2}, {3, 0, -4}, {1, 1, -4}, {2, 1, -2}, {3, 1, -4}, {2, 2, 2}};
  private static final int[][] CONSTANT = {{1, 1, 2}, {2, 1, 2}, {1, 2, -1}};

  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mSquare = new ArrayList<>();
  private final List<Z[]> mCross = new ArrayList<>();
  private final List<Z> mPacked = new ArrayList<>();
  private final List<Integer> mRowBits = new ArrayList<>();
  private int mDigitBits = 0;
  private Z mDigitMask;

  /** Construct the sequence. */
  public A285165() {
    super(3);
    hasRAM(true);
    mRows.add(new Z[] {Z.ONE});
    mRowBits.add(1);
  }

  private static Z eval(final int[][] poly, final List<Z[]> rows, final int t, final int u, final boolean axis) {
    Z result = Z.ZERO;
    for (final int[] term : poly) {
      final int i = t - term[0];
      final int j = u - term[1];
      if (i >= 0 && j >= 0 && (!axis || j == 0)) {
        result = result.add(rows.get(i + j)[j].multiply(term[2]));
      }
    }
    return result;
  }

  private static int constant(final int i, final int j) {
    for (final int[] term : CONSTANT) {
      if (term[0] == i && term[1] == j) {
        return term[2];
      }
    }
    return 0;
  }

  private Z pack(final Z[] row) {
    Z result = Z.ZERO;
    for (int j = row.length - 1; j >= 0; --j) {
      result = result.shiftLeft(mDigitBits).add(row[j]);
    }
    return result;
  }

  private Z[] unpack(Z polynomial, final int degree) {
    final Z[] row = new Z[degree + 1];
    for (int j = 0; j <= degree; ++j) {
      row[j] = polynomial.and(mDigitMask);
      polynomial = polynomial.shiftRight(mDigitBits);
    }
    assert polynomial.isZero();
    return row;
  }

  private void appendProducts(final int degree) {
    int pairBits = 0;
    for (int i = 0; i <= degree; ++i) {
      pairBits = Math.max(pairBits, mRowBits.get(i) + mRowBits.get(degree - i));
    }
    // For a fixed coefficient there are at most (degree+1)^2 summands.
    // All coefficients are nonnegative, so an adequate radix prevents carries.
    final int required = pairBits + 2 * (Integer.SIZE - Integer.numberOfLeadingZeros(degree + 1));
    if (required > mDigitBits) {
      mDigitBits = (required + 31) & ~31;
      mDigitMask = Z.ONE.shiftLeft(mDigitBits).subtract(1);
      mPacked.clear();
    }
    while (mPacked.size() <= degree) {
      mPacked.add(pack(mRows.get(mPacked.size())));
    }
    Z square = Z.ZERO;
    Z cross = Z.ZERO;
    for (int i = 0; i <= degree; ++i) {
      final int j = degree - i;
      final Z packed = mPacked.get(i);
      cross = cross.add(packed.multiply(mRows.get(j)[0]));
      if (i <= j) {
        final Z product = packed.multiply(mPacked.get(j));
        square = square.add(i == j ? product : product.multiply2());
      }
    }
    mSquare.add(unpack(square, degree));
    // The u^0 coefficient of C*B is B^2.
    mCross.add(unpack(cross, degree));
  }

  private void appendRow(final int degree) {
    appendProducts(degree - 1);
    final Z[] row = new Z[degree + 1];
    int rowBits = 0;
    for (int i = 0; i <= degree; ++i) {
      final int j = degree - i;
      // Take [t^i*u^(j+1)] of the numerator and solve for C[i,j].
      // All terms other than the immediately preceding entry have lower degree.
      final int u = j + 1;
      final Z value = (i == 0 ? Z.ZERO : row[u].multiply2())
        .add(eval(CC, mSquare, i, u, false))
        .add(eval(BB, mCross, i, u, true))
        .add(eval(CB, mCross, i, u, false))
        .add(eval(C, mRows, i, u, false))
        .add(eval(B, mRows, i, u, true))
        .add(constant(i, u));
      if (value.signum() < 0) {
        throw new ArithmeticException("Negative c-net count");
      }
      row[j] = value;
      rowBits = Math.max(rowBits, value.bitLength());
    }
    mRows.add(row);
    mRowBits.add(rowBits);
  }

  @Override
  protected Z compute(final int n, final int k) {
    while (mRows.size() <= n) {
      appendRow(mRows.size());
    }
    return mRows.get(n)[k];
  }
}
