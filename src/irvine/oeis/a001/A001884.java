package irvine.oeis.a001;

import java.util.HashMap;
import java.util.Map;

import irvine.math.api.Matrix;
import irvine.math.function.Functions;
import irvine.math.group.MatrixRing;
import irvine.math.group.PolynomialRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A001884 Hit polynomials.
 * @author Sean A. Irvine
 */
public class A001884 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A001884(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A001884() {
    super(1);
  }

  protected int coeff() {
    return 1;
  }

  protected final PolynomialRing<Z> mRing = new PolynomialRing<>(Integers.SINGLETON);

  private int mN = coeff() - 1;

  protected Matrix<Polynomial<Z>> a(final int n) {
    final Matrix<Polynomial<Z>> m = new DefaultMatrix<>(n, n, mRing.zero());
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        m.set(i, j, Math.abs(i - j) <= 1 ? mRing.x() : mRing.one());
      }
    }
    return m;
  }

  @Override
  public Z next() {
    final Matrix<Polynomial<Z>> board = a(++mN);
    final Z[] available = new Z[mN + 1];
    available[mN] = Z.ZERO;
    for (int i = mN - 1; i >= 0; --i) {
      available[i] = available[i + 1];
      for (int j = 0; j < mN; ++j) {
        if (mRing.x().equals(board.get(i, j))) {
          available[i] = available[i].setBit(j);
        } else if (!mRing.one().equals(board.get(i, j))) {
          return new MatrixRing<>(mN, mRing).permanent(board).coeff(coeff());
        }
      }
    }
    // Count rook placements by size, retaining occupied columns only while
    // they can still be hit in a later row.
    Map<Z, Polynomial<Z>> states = new HashMap<>();
    states.put(Z.ZERO, mRing.one());
    for (int i = 0; i < mN; ++i) {
      final Map<Z, Polynomial<Z>> next = new HashMap<>();
      for (final Map.Entry<Z, Polynomial<Z>> e : states.entrySet()) {
        final Z mask = e.getKey();
        next.merge(mask.and(available[i + 1]), e.getValue(), mRing::add);
        for (int j = 0; j < mN; ++j) {
          if (!mask.testBit(j) && mRing.x().equals(board.get(i, j))) {
            next.merge(mask.setBit(j).and(available[i + 1]), e.getValue().shift(1), mRing::add);
          }
        }
      }
      states = next;
    }
    // Invert the binomial moments r_k (n-k)! of the hit counts.
    final Polynomial<Z> rooks = states.get(Z.ZERO);
    Z sum = Z.ZERO;
    for (int k = mN; k >= coeff(); --k) {
      sum = rooks.coeff(k).multiply(Functions.FACTORIAL.z(mN - k)).multiply(Binomial.binomial(k, coeff())).subtract(sum);
    }
    return sum;
  }
}
