package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Integer exponential series for the finite towers of 1+x.
 * @author Gregory Morse
 */
public class TetrationDerivatives {
  private final List<Z[]> mValues = new ArrayList<>();
  private final List<Z[]> mExponents = new ArrayList<>();
  private final int mHeight;
  private Z[] mBinomial = {Z.ONE};

  /**
   * Choose the largest height that will be requested.
   * @param height maximum height
   */
  public TetrationDerivatives(final int height) {
    mHeight = height;
    mValues.add(new Z[] {Z.ONE});
    mExponents.add(new Z[] {Z.ZERO});
  }

  private static Z get(final List<Z[]> table, final int n, final int h) {
    final Z[] row = table.get(n);
    return row[Math.min(h, row.length - 1)];
  }

  private void append(final int degree) {
    final Z[] choose = new Z[degree + 1];
    final Z[] logWeights = new Z[degree + 1];
    choose[0] = Z.ONE;
    logWeights[0] = Z.ZERO;
    for (int j = 1; j <= degree; ++j) {
      choose[j] = j == degree ? Z.ONE : mBinomial[j - 1].add(mBinomial[j]);
      final Z weight = choose[j].multiply(Functions.FACTORIAL.z(j - 1));
      logWeights[j] = (j & 1) == 0 ? weight.negate() : weight;
    }
    // At degree n, all heights h >= n agree.
    final int top = Math.min(mHeight, degree);
    final Z[] powers = new Z[top + 1];
    final Z[] exponent = new Z[top + 1];
    powers[0] = Z.ZERO;
    exponent[0] = Z.ZERO;
    for (int h = 1; h <= top; ++h) {
      Z c = Z.ZERO;
      for (int j = 1; j <= degree; ++j) {
        c = c.add(logWeights[j].multiply(get(mValues, degree - j, h - 1)));
      }
      exponent[h] = c;
      Z sum = c;
      for (int j = 1; j < degree; ++j) {
        sum = sum.add(mBinomial[j - 1].multiply(get(mExponents, j, h)).multiply(get(mValues, degree - j, h)));
      }
      powers[h] = sum;
    }
    mValues.add(powers);
    mExponents.add(exponent);
    mBinomial = choose;
  }

  /**
   * Return the indicated derivative at one.
   * @param degree derivative order
   * @param height tower height
   * @return derivative
   */
  public Z get(final int degree, final int height) {
    while (mValues.size() <= degree) {
      append(mValues.size());
    }
    return get(mValues, degree, height);
  }
}
