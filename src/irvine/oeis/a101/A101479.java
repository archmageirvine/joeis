package irvine.oeis.a101;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A101479 Triangular matrix T, read by rows, where row n equals row (n-1) of T^(n-1) after appending '1' for the main diagonal.
 * @author Gregory Morse
 */
public class A101479 extends CompletedRowTriangle {

  private final List<List<Z[]>> mPowers = new ArrayList<>();

  // Multiply a row by the lower triangular matrix on its right.
  private Z[] multiply(final Z[] row, final List<Z[]> matrix) {
    final Z[] res = new Z[row.length];
    Arrays.fill(res, Z.ZERO);
    for (int i = 0; i < row.length; ++i) {
      final Z[] r = matrix.get(i);
      for (int j = 0; j <= i; ++j) {
        res[j] = res[j].add(row[i].multiply(r[j]));
      }
    }
    return res;
  }

  // Squaring a lower triangular matrix never changes the already
  // computed rows when an additional row is appended to the matrix.
  protected Z[] powerRow(final int n, final Z exponent) {
    if (exponent.isZero()) {
      final Z[] unit = new Z[n + 1];
      Arrays.fill(unit, Z.ZERO);
      unit[n] = Z.ONE;
      return unit;
    }
    Z[] row = null;
    List<Z[]> power = mRows;
    for (int bit = 0; bit < exponent.bitLength(); ++bit) {
      if (bit > 0) {
        if (mPowers.size() < bit) {
          mPowers.add(new ArrayList<>());
        }
        final List<Z[]> square = mPowers.get(bit - 1);
        while (square.size() <= n) {
          square.add(multiply(power.get(square.size()), power));
        }
        power = square;
      }
      if (exponent.testBit(bit)) {
        row = row == null ? power.get(n) : multiply(row, power);
      }
    }
    return row;
  }

  protected Z exponent(final int n) {
    return Z.valueOf(n);
  }

  @Override
  protected Z[] computeRow(final int n) {
    if (n <= 1) {
      return n == 0 ? new Z[] {Z.ONE} : new Z[] {Z.ONE, Z.ONE};
    }
    final Z[] row = Arrays.copyOf(powerRow(n - 1, exponent(n - 1)), n + 1);
    row[n] = Z.ONE;
    return row;
  }
}
