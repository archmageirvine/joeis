package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * Permutations avoiding a specified absolute difference between consecutive values.
 * @author Gregory Morse
 */
public class ForbiddenAdjacentDifferenceSequence extends AbstractSequence {

  /** Select a column, a shifted diagonal, or the whole array. */
  protected enum Mode {
    COLUMN, DIAGONAL, ARRAY
  }

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final Sequence mSeq;

  /**
   * Choose the arguments of the count.
   * @param parameter forbidden distance for a column, number of extra letters for a diagonal
   * @param mode choice of indices
   */
  protected ForbiddenAdjacentDifferenceSequence(final int parameter, final Mode mode) {
    super(0);
    if (mode == Mode.COLUMN) {
      mSeq = new LambdaSequence(0, n -> count(Math.toIntExact(n), parameter));
    } else if (mode == Mode.DIAGONAL) {
      mSeq = new LambdaSequence(0, n -> count(Math.toIntExact(n + parameter), Math.toIntExact(n)));
    } else {
      mSeq = new LambdaArray(0, 0, 0, -1, ForbiddenAdjacentDifferenceSequence::count);
    }
  }

  private static Polynomial<Z> path(final int edges) {
    final Polynomial<Z> result = RING.empty();
    result.add(Z.ONE);
    for (int j = 1; j <= edges; ++j) {
      // With j chosen edges and c runs, there are c reversible blocks.
      // The unselected edges delimit runs in any of edges-j+1 slots.
      Z total = Z.ZERO;
      for (int c = 1; c <= Math.min(j, edges - j + 1); ++c) {
        total = total.add(Binomial.binomial(j - 1, c - 1).multiply(Binomial.binomial(edges - j + 1, c)).shiftLeft(c));
      }
      result.add(total);
    }
    return result;
  }

  static Z count(final int n, final int k) {
    if (k == 0 || k >= n) {
      return Functions.FACTORIAL.z(n);
    }
    // The forbidden edges form k disjoint paths on the residue classes mod k.
    final int q = n / k;
    final int r = n % k;
    final int degree = n - k;
    final Polynomial<Z> blocks = RING.multiply(RING.pow(path(q - 1), k - r, degree), RING.pow(path(q), r, degree), degree);
    Z result = Z.ZERO;
    for (int j = 0; j <= degree; ++j) {
      final Z term = blocks.coeff(j).multiply(Functions.FACTORIAL.z(n - j));
      result = (j & 1) == 0 ? result.add(term) : result.subtract(term);
    }
    return result;
  }

  @Override
  public Z next() {
    return mSeq.next();
  }
}
