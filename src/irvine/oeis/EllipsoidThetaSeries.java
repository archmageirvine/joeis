package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Theta series of a positive definite Gram form, by exact ellipsoid enumeration.
 * @author Gregory Morse
 */
public class EllipsoidThetaSeries extends Sequence0 {

  private final long[][] mGram;
  private final int mStep;
  private final Q[][] mDecomposition;
  private final long[] mVector;
  private long[] mCounts = {};
  private int mN = -1;

  /**
   * Construct the series.
   * @param gram symmetric positive definite integer Gram matrix
   * @param step coefficient n counts vectors of squared norm step*n
   */
  protected EllipsoidThetaSeries(final long[][] gram, final int step) {
    mGram = gram;
    mStep = step;
    final int d = gram.length;
    mVector = new long[d];
    mDecomposition = new Q[d][d];
    // LDL decomposition in completed-square form, with no square roots.
    for (int i = 0; i < d; ++i) {
      for (int j = i; j < d; ++j) {
        Q t = new Q(gram[i][j]);
        for (int k = 0; k < i; ++k) {
          t = t.subtract(mDecomposition[k][k].multiply(mDecomposition[k][i]).multiply(mDecomposition[k][j]));
        }
        if (j == i) {
          if (t.signum() <= 0) {
            throw new IllegalArgumentException("Gram matrix is not positive definite");
          }
          mDecomposition[i][i] = t;
        } else {
          mDecomposition[i][j] = t.divide(mDecomposition[i][i]);
        }
      }
    }
  }

  private void lastCoordinate(final long lo, final long hi) {
    long cross = 0;
    long fixed = 0;
    for (int j = 1; j < mVector.length; ++j) {
      cross += 2 * mVector[j] * mGram[0][j];
      for (int k = 1; k < mVector.length; ++k) {
        fixed += mVector[j] * mGram[j][k] * mVector[k];
      }
    }
    final long a = mGram[0][0];
    long norm = (a * lo + cross) * lo + fixed;
    long difference = a * (2 * lo + 1) + cross;
    for (long x = lo; x <= hi; ++x) {
      if (norm % mStep == 0) {
        final int index = Math.toIntExact(norm / mStep);
        mCounts[index] = Math.addExact(mCounts[index], norm == 0 ? 1 : 2);
      }
      norm += difference;
      difference += 2 * a;
    }
  }

  private void enumerate(final int i, final Q budget, final boolean origin) {
    final Q[] row = mDecomposition[i];
    Q center = Q.ZERO;
    for (int j = i + 1; j < row.length; ++j) {
      center = center.add(row[j].multiply(mVector[j]));
    }
    // With center = u/v, use the integer bound for |v*x+u|.
    final Z v = center.den();
    final Z radius = Functions.SQRT.z(budget.divide(row[i]).multiply(v.square()).floor());
    final long lower = new Q(radius.negate().subtract(center.num()), v).ceiling().longValueExact();
    final long upper = new Q(radius.subtract(center.num()), v).floor().longValueExact();
    // Count one of each pair x and -x by making its last nonzero coordinate positive.
    final long lo = origin ? Math.max(0, lower) : lower;
    if (i == 0) {
      lastCoordinate(lo, upper);
    } else {
      for (long x = lo; x <= upper; ++x) {
        mVector[i] = x;
        enumerate(i - 1, budget.subtract(row[i].multiply(center.add(x).square())), origin && x == 0);
      }
    }
  }

  // D[i] is the leading principal minor of size i. Scaling the remaining
  // budget by D[i+1] clears all denominators in the Schur complement.
  private void enumerateIntegral(final int i, final long budget, final boolean origin, final long[][] rows) {
    final long[] row = rows[i];
    final long d = row[i];
    long u = 0;
    for (int j = i + 1; j < row.length; ++j) {
      u = Math.addExact(u, Math.multiplyExact(row[j], mVector[j]));
    }
    final long limit = Math.multiplyExact(budget, i == 0 ? 1 : rows[i - 1][i - 1]);
    final long radius = Functions.SQRT.l(limit);
    final long lower = Math.negateExact(Math.floorDiv(Math.addExact(radius, u), d));
    final long upper = Math.floorDiv(Math.subtractExact(radius, u), d);
    for (long x = origin ? Math.max(0, lower) : lower; x <= upper; ++x) {
      final long t = Math.addExact(Math.multiplyExact(x, d), u);
      final long left = (limit - t * t) / d;
      if (i == 0) {
        final long norm = (mCounts.length - 1L) * mStep - left;
        if (norm % mStep == 0) {
          final int k = (int) (norm / mStep);
          mCounts[k] = Math.addExact(mCounts[k], norm == 0 ? 1 : 2);
        }
      } else {
        mVector[i] = x;
        enumerateIntegral(i - 1, left, origin && x == 0, rows);
      }
    }
  }

  private void expand(final int size) {
    final int dim = mGram.length;
    final long bound = (size - 1L) * mStep;
    mCounts = new long[size];
    if (dim >= 10) {
      try {
        final long[][] rows = new long[dim][dim];
        long det = 1;
        for (int i = 0; i < dim; ++i) {
          det = mDecomposition[i][i].multiply(det).toZ().longValueExact();
          rows[i][i] = det;
          for (int j = i + 1; j < dim; ++j) {
            rows[i][j] = mDecomposition[i][j].multiply(det).toZ().longValueExact();
          }
        }
        enumerateIntegral(dim - 1, Math.multiplyExact(bound, det), true, rows);
        return;
      } catch (final ArithmeticException e) {
        // A scaled intermediate may exceed a long even for small norms.
        mCounts = new long[size];
      }
    }
    enumerate(dim - 1, new Q(bound), true);
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      // In high dimensions even a small increase in radius can multiply the work.
      expand(mGram.length >= 10 ? mN + 1 : Math.max(32, Math.multiplyExact(2, mCounts.length)));
    }
    return Z.valueOf(mCounts[mN]);
  }
}
