package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.IntFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Transforms rows and diagonals of the coefficients in successive substitutions of a series.
 * @author Gregory Morse
 */
public class IterationTransformTriangle extends Triangle {

  /** Form of the transform. */
  public enum Mode {
    /** Map a row to the corresponding diagonal. */
    ROW_TO_DIAGONAL,
    /** Map each diagonal to the next diagonal. */
    DIAGONAL_SHIFT,
    /** Diagonal shift for x*exp(x), with the coefficient in column k scaled by (n-k)!. */
    EXPONENTIAL
  }

  /** Rule for choosing a coefficient from the already determined lower degrees. */
  @FunctionalInterface
  public interface RootChooser {
    /**
     * Select a coefficient of the series.
     * @param degree degree of the coefficient to choose
     * @param iterate coefficient given iteration count and degree, with the new coefficient initially zero
     * @return the new coefficient
     */
    Z coefficient(int degree, BiFunction<Integer, Integer, Z> iterate);
  }

  private final Mode mMode;
  private final IntFunction<Z> mCoefficient;
  private final IntFunction<Z> mFirstColumn;
  private final RootChooser mRootChooser;
  private final List<Z[]> mSubstitution = new ArrayList<>();
  private final List<Z[]> mDiagonal = new ArrayList<>();
  private final List<Z[]> mTransform = new ArrayList<>();
  private final List<Z[]> mDifferences = new ArrayList<>();

  /**
   * Construct the transform for a series that starts with x.
   * @param offset sequence offset
   * @param mode form of the transform
   * @param coefficient coefficient of x^(n+1), or null in exponential mode
   */
  public IterationTransformTriangle(final int offset, final Mode mode, final IntFunction<Z> coefficient) {
    this(offset, mode, coefficient, null, null);
  }

  /**
   * Construct a diagonal shift with a prescribed first column.
   * @param offset sequence offset
   * @param firstColumn the prescribed first column, starting with 1
   */
  public IterationTransformTriangle(final int offset, final IntFunction<Z> firstColumn) {
    this(offset, Mode.DIAGONAL_SHIFT, null, firstColumn, null);
  }

  /**
   * Choose successive coefficients of a series starting with x.
   * @param offset sequence offset
   * @param chooser degree and a function giving coefficients of iterates of the series so far
   */
  public IterationTransformTriangle(final int offset, final RootChooser chooser) {
    this(offset, Mode.DIAGONAL_SHIFT, null, null, chooser);
  }

  private IterationTransformTriangle(final int offset, final Mode mode, final IntFunction<Z> coefficient,
                                     final IntFunction<Z> firstColumn,
                                     final RootChooser chooser) {
    setOffset(offset);
    hasRAM(true);
    mMode = mode;
    mCoefficient = coefficient;
    mFirstColumn = firstColumn;
    mRootChooser = chooser;
    final Z[] one = {Z.ONE};
    mSubstitution.add(one);
    mDiagonal.add(one);
    mTransform.add(one);
    mDifferences.add(one);
  }

  private Z[] substitution(final int n) {
    final Z[] c = new Z[n + 1];
    if (mMode == Mode.EXPONENTIAL) {
      for (int k = 0; k <= n; ++k) {
        c[k] = Binomial.binomial(n, k).multiply(Z.valueOf(k + 1).pow(n - k));
      }
    } else {
      // C(n,k) is [x^(n+1)] f(x)^(k+1). Multiply the preceding power by f.
      c[0] = mCoefficient == null ? Z.ZERO : mCoefficient.apply(n);
      for (int k = 1; k <= n; ++k) {
        Z sum = Z.ZERO;
        for (int j = 0; j <= n - k; ++j) {
          final Z value = mSubstitution.get(j)[0];
          if (!value.isZero()) {
            sum = sum.add(value.multiply(mSubstitution.get(n - j - 1)[k - 1]));
          }
        }
        c[k] = sum;
      }
    }
    if (mRootChooser != null) {
      final Z[] differences = differenceRow(n, c);
      c[0] = mRootChooser.coefficient(n + 1, (t, e) -> e == n + 1 ? evaluate(differences, t) : iterationCoefficient(t, e));
      // Changing [x^(n+1)] f by d changes [x^(n+1)] f^(t) by t*d.
      differences[1] = differences[1].add(c[0]);
      mDifferences.add(differences);
    }
    return c;
  }

  private Z[] powerRow(final int n, final int iterations) {
    // Expand C^t = (I + N)^t, where the strictly lower triangular N is nilpotent.
    final Z[] r = new Z[n + 1];
    Arrays.fill(r, Z.ZERO);
    r[n] = Z.ONE;
    Z[] power = r.clone();
    for (int exponent = 1; exponent <= Math.min(n, iterations); ++exponent) {
      final Z[] next = new Z[power.length - 1];
      Arrays.fill(next, Z.ZERO);
      for (int j = 1; j < power.length; ++j) {
        if (!power[j].isZero()) {
          final Z[] c = mSubstitution.get(j);
          for (int k = 0; k < j; ++k) {
            if (!c[k].isZero()) {
              next[k] = next[k].add(power[j].multiply(c[k]));
            }
          }
        }
      }
      final Z binomial = Binomial.binomial(iterations, exponent);
      for (int k = 0; k < next.length; ++k) {
        r[k] = r[k].add(binomial.multiply(next[k]));
      }
      power = next;
    }
    return r;
  }

  private Z[] shift(final int n, final Z[] r) {
    // Diagonals are R*p(t), so their shift T satisfies T*R = R*C.
    // R is unit lower triangular; solve this row by back substitution.
    final Z[] row = r.clone();
    for (int j = 1; j <= n; ++j) {
      final Z[] c = mSubstitution.get(j);
      for (int k = 0; k < j; ++k) {
        row[k] = row[k].add(r[j].multiply(c[k]));
      }
    }
    for (int j = n; j > 0; --j) {
      final Z[] d = mDiagonal.get(j);
      for (int k = 0; k < j; ++k) {
        row[k] = row[k].subtract(row[j].multiply(d[k]));
      }
    }
    return row;
  }

  private void ensure(final int last) {
    while (mTransform.size() <= last) {
      final int n = mTransform.size();
      if (mSubstitution.size() <= n) {
        mSubstitution.add(substitution(n));
      }
      final Z[] c = mSubstitution.get(n);
      final Z[] r = powerRow(n, n);
      mDiagonal.add(r);
      final Z[] row = mMode == Mode.ROW_TO_DIAGONAL ? r : shift(n, r);
      if (mFirstColumn != null) {
        // Adding d*x^(n+1) changes only C(n,0), R(n,0) and T(n,0),
        // by d, n*d and d respectively.
        final Z target = mFirstColumn.apply(n);
        final Z delta = target.subtract(row[0]);
        c[0] = delta;
        r[0] = r[0].add(delta.multiply(n));
        row[0] = target;
      }
      if (mMode == Mode.EXPONENTIAL) {
        // C uses n!-scaled coefficients. Undo that change of basis and
        // multiply by (n-k)!; the net divisor is binomial(n,k).
        for (int k = 0; k <= n; ++k) {
          final Z[] qr = row[k].divideAndRemainder(Binomial.binomial(n, k));
          if (!qr[1].isZero()) {
            throw new ArithmeticException("Nonintegral normalized coefficient");
          }
          row[k] = qr[0];
        }
      }
      mTransform.add(row);
    }
  }

  /**
   * Get a coefficient of the series for an unscaled transform.
   * @param exponent positive exponent of x
   * @return the coefficient of x^exponent
   */
  public Z rootCoefficient(final long exponent) {
    return substitutionCoefficient(Math.toIntExact(exponent - 1), 0);
  }

  /**
   * Get a fixed column as a function starting with its diagonal term.
   * @param k column number
   * @param offset index of its first term
   * @return the indexed column
   */
  public Function<Long, Z> column(final int k, final int offset) {
    return n -> get(Math.toIntExact(n - offset + k), k);
  }

  /**
   * Get a coefficient of a power of the underlying series.
   * @param n degree minus one
   * @param k power minus one
   * @return the substitution matrix entry at (n,k)
   */
  public Z substitutionCoefficient(final int n, final int k) {
    if (k > n) {
      return Z.ZERO;
    }
    if (mFirstColumn != null) {
      ensure(n);
    } else {
      while (mSubstitution.size() <= n) {
        mSubstitution.add(substitution(mSubstitution.size()));
      }
    }
    return mSubstitution.get(n)[k];
  }

  /**
   * Get a coefficient in an iterate. Exponential coefficients are multiplied
   * by (exponent-1)!.
   * @param iterations number of substitutions
   * @param exponent positive exponent of x
   * @return the requested coefficient
   */
  public Z iterationCoefficient(final int iterations, final int exponent) {
    final int n = exponent - 1;
    substitutionCoefficient(n, 0);
    while (mDifferences.size() <= n) {
      final int row = mDifferences.size();
      mDifferences.add(differenceRow(row, mSubstitution.get(row)));
    }
    return evaluate(mDifferences.get(n), iterations);
  }

  private Z[] differenceRow(final int row, final Z[] c) {
    final Z[] values = new Z[row + 1];
    values[0] = Z.ZERO;
    for (int j = 1; j <= row; ++j) {
      Z sum = Z.ZERO;
      for (int k = j - 1; k < row; ++k) {
        if (!c[k].isZero()) {
          sum = sum.add(c[k].multiply(mDifferences.get(k)[j - 1]));
        }
      }
      values[j] = sum;
    }
    return values;
  }

  private Z evaluate(final Z[] values, final int iterations) {
    Z result = values[0];
    for (int j = 1; j <= Math.min(iterations, values.length - 1); ++j) {
      result = result.add(Binomial.binomial(iterations, j).multiply(values[j]));
    }
    return result;
  }

  /**
   * Generate a series such that the diagonal of its substitution iterates is 1,0,0,...
   * @param first degree of its initial term
   * @return the coefficients, indexed by degree
   */
  public Function<Long, Z> inverseDiagonal(final int first) {
    final List<Z> coefficients = new ArrayList<>();
    coefficients.add(Z.ONE);
    return n -> {
      final int k = Math.toIntExact(n - first);
      while (coefficients.size() <= k) {
        final int t = coefficients.size();
        final int row = first + t - 1;
        substitutionCoefficient(row, 0);
        final Z[] power = powerRow(row, t);
        Z sum = Z.ZERO;
        for (int j = 0; j < t; ++j) {
          sum = sum.add(power[first + j - 1].multiply(coefficients.get(j)));
        }
        coefficients.add(sum.negate());
      }
      return coefficients.get(k);
    };
  }

  /**
   * Sum an antidiagonal of the iteration coefficients, starting with the identity series.
   * @param n antidiagonal number, starting at zero
   * @return the sum
   */
  public Z iterationAntidiagonalSum(final long n) {
    final int index = Math.toIntExact(n);
    Z sum = Z.ZERO;
    for (int t = 0; t <= index; ++t) {
      sum = sum.add(iterationCoefficient(t, index + 1 - t));
    }
    return sum;
  }

  /**
   * Get a diagonal of the iteration coefficients, indexed from exponent 1.
   * @param shift iteration count minus exponent
   * @return the diagonal
   */
  public Function<Long, Z> iterateDiagonal(final int shift) {
    return n -> iterationCoefficient(Math.toIntExact(n + shift), Math.toIntExact(n));
  }

  /**
   * Get a fixed iterate, indexed from exponent 1.
   * @param iterations iteration count
   * @return the coefficients of that iterate
   */
  public Function<Long, Z> iterateRow(final int iterations) {
    return n -> iterationCoefficient(iterations, Math.toIntExact(n));
  }

  @Override
  protected Z compute(final int n, final int k) {
    ensure(n);
    return mTransform.get(n)[k];
  }
}
