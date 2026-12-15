package irvine.oeis;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.math.api.Matrix;
import irvine.math.function.Functions;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.partition.IntegerPartition;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;

/**
 * Change of basis matrices for symmetric functions, by degree and then
 * by increasing Heinz number of the row and column partitions.
 * @author Gregory Morse
 */
public class SymmetricFunctionTransition extends Sequence1 {

  /** Bases of symmetric functions. */
  public enum Basis {
    /** Elementary. */
    ELEMENTARY,
    /** Complete homogeneous. */
    COMPLETE,
    /** Monomial. */
    MONOMIAL,
    /** Forgotten. */
    FORGOTTEN,
    /** Power sum. */
    POWER,
    /** Schur. */
    SCHUR
  }

  private final Basis mFrom;
  private final Basis mTo;
  private final boolean mAugmented;
  private int mN = 0;
  private final List<int[]> mParts = new ArrayList<>();
  private Matrix<Q> mMatrix;
  private int mRow;
  private int mCol;

  /**
   * Construct the sequence.
   * @param from source basis
   * @param to target basis
   * @param augmented apply the integral normalization of the source in power sums
   */
  public SymmetricFunctionTransition(final Basis from, final Basis to, final boolean augmented) {
    mFrom = from;
    mTo = to;
    mAugmented = augmented;
  }

  private static Z heinz(final int[] parts) {
    Z h = Z.ONE;
    for (final int part : parts) {
      h = h.multiply(Functions.PRIME.z(part));
    }
    return h;
  }

  // Coefficient of x^v in p(u), optionally multiplied by the Vandermonde
  // determinant. In the latter case the residual exponents at the leaves
  // must be a permutation of (length-1,...,0), by their sum.
  private static Z coefficient(final int[] u, final int k, final int[] v, final boolean alternating) {
    int sign = 1;
    if (alternating) {
      for (int i = 0; i < v.length; ++i) {
        for (int j = 0; j < i; ++j) {
          if (v[j] == v[i]) {
            return Z.ZERO;
          }
          if (v[j] < v[i]) {
            sign = -sign;
          }
        }
      }
    }
    if (k == u.length) {
      return Z.valueOf(sign);
    }
    Z total = Z.ZERO;
    for (int i = 0; i < v.length; ++i) {
      if (v[i] >= u[k]) {
        v[i] -= u[k];
        total = total.add(coefficient(u, k + 1, v, alternating));
        v[i] += u[k];
      }
    }
    return total;
  }

  private Z factor(final Basis basis, final int[] u) {
    switch (basis) {
      case MONOMIAL:
      case FORGOTTEN:
        return Functions.FACTORIAL.z(u.length).divide(IntegerPartition.multiplicity(u));
      case SCHUR:
        return Functions.FACTORIAL.z(mN).divide(IntegerPartition.numStandardYoungTableaux(u));
      default:
        Z product = Z.ONE;
        for (final int part : u) {
          product = product.multiply(Functions.FACTORIAL.z(part));
        }
        return product;
    }
  }

  private Matrix<Q> powerSums(final MatrixField<Q> field, final Basis basis) {
    if (basis == Basis.POWER) {
      return field.one();
    }
    final int size = mParts.size();
    final boolean monomial = basis == Basis.MONOMIAL || basis == Basis.FORGOTTEN;
    final boolean schur = basis == Basis.SCHUR;
    Matrix<Q> result = new DefaultMatrix<>(size, size, Q.ZERO);
    for (int i = 0; i < size; ++i) {
      final int[] u = mParts.get(i);
      final Z z = IntegerPartition.aut(u);
      for (int j = 0; j < size; ++j) {
        final int[] v = mParts.get(j).clone();
        if (schur) {
          // Frobenius character formula.
          for (int k = 0; k < v.length; ++k) {
            v[k] += v.length - 1 - k;
          }
        }
        final Z c = coefficient(u, 0, v, schur);
        if (monomial) {
          result.set(i, j, new Q(c));
        } else {
          // Complete and monomial bases are dual; Schur is self-dual.
          result.set(j, i, new Q(c, z));
        }
      }
    }
    if (monomial) {
      result = field.inverse(result);
    }
    if (basis == Basis.ELEMENTARY || basis == Basis.FORGOTTEN) {
      // The standard involution sends p_r to (-1)^(r-1) p_r.
      for (int j = 0; j < size; ++j) {
        if (((mN - mParts.get(j).length) & 1) != 0) {
          for (int i = 0; i < size; ++i) {
            result.set(i, j, result.get(i, j).negate());
          }
        }
      }
    }
    return result;
  }

  private void advance() {
    mParts.clear();
    final IntegerPartition partitions = new IntegerPartition(++mN);
    int[] p;
    while ((p = partitions.next()) != null) {
      mParts.add(p);
    }
    mParts.sort(Comparator.comparing(SymmetricFunctionTransition::heinz));
    final MatrixField<Q> field = new MatrixField<>(mParts.size(), Rationals.SINGLETON);
    mMatrix = field.multiply(powerSums(field, mFrom), field.inverse(powerSums(field, mTo)));
    mRow = 0;
  }

  @Override
  public Z next() {
    if (mRow == mParts.size()) {
      advance();
    }
    final Q value = mMatrix.get(mRow, mCol);
    final Q term = mAugmented ? value.multiply(factor(mFrom, mParts.get(mRow))) : value;
    if (!term.isInteger()) {
      throw new ArithmeticException();
    }
    if (++mCol == mParts.size()) {
      mCol = 0;
      ++mRow;
    }
    return term.num();
  }
}
