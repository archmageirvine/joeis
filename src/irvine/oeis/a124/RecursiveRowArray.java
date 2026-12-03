package irvine.oeis.a124;

import irvine.math.MemoryFunction3;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.RectangularArray;

/**
 * Recursive row series in which every shifted summand uses earlier columns.
 * @author Gregory Morse
 */
class RecursiveRowArray extends RectangularArray {

  enum Mode {
    ROW_POWER,
    PRODUCT_POWER,
    PRODUCT_ROW
  }

  private static final class Coefficients extends MemoryFunction3<Z, Z> {
    private final Mode mMode;

    private Coefficients(final Mode mode) {
      mMode = mode;
    }

    private Z coefficient(final Z row, final Z power, final int column) {
      return column == 0 ? Z.ONE : power.isZero() ? Z.ZERO : get(row, power, Z.valueOf(column));
    }

    @Override
    protected Z compute(final Z row, final Z power, final Z column) {
      final int c = column.intValueExact();
      if (row.isZero()) {
        return Binomial.binomial(power.add(c - 1), c);
      }
      if (power.isOne()) {
        // Separate the k=0 term. All other terms have a positive shift.
        Z sum = mMode == Mode.ROW_POWER ? Binomial.binomial(row.add(c - 1), c) : Z.ZERO;
        for (int k = 1; k <= c; ++k) {
          final Z rk = row.multiply(k);
          if (mMode == Mode.PRODUCT_ROW) {
            sum = sum.add(coefficient(rk, rk, c - k));
          } else {
            sum = sum.add(coefficient(Z.valueOf(k), mMode == Mode.ROW_POWER ? row : rk, c - k));
          }
        }
        return sum;
      }
      // If B=A^power, use A*B'=power*A'*B to obtain the next coefficient.
      final Z p1 = power.add(1);
      Z sum = Z.ZERO;
      for (int k = 1; k <= c; ++k) {
        sum = sum.add(p1.multiply(k).subtract(c)
          .multiply(coefficient(row, Z.ONE, k)).multiply(coefficient(row, power, c - k)));
      }
      return sum.divide(c);
    }
  }

  RecursiveRowArray(final Mode mode, final boolean raiseToRow) {
    this(new Coefficients(mode), raiseToRow);
  }

  private RecursiveRowArray(final Coefficients f, final boolean raiseToRow) {
    super((r, c) -> f.coefficient(Z.valueOf(r), raiseToRow ? Z.valueOf(r) : Z.ONE, c));
  }
}
