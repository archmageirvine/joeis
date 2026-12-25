package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.MemoryFunction1;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Matching polynomials of fixed-width rectangular or cylindrical grid strips.
 * @author Gregory Morse
 */
public class StripMatchingTriangle extends BaseTriangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<List<Polynomial<Z>>> mTransfer = new ArrayList<>();
  private List<List<Polynomial<Z>>> mPower = new ArrayList<>();
  private final int mStates;
  private final int mWidth;
  private final boolean mCyclic;
  private final MemoryFunction1<Polynomial<Z>> mRows = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      return n == 0 ? RING.one() : advance();
    }
  };

  /**
   * Give the strip width and whether to join its first and last columns.
   * At length two the two cycle edges are distinct.
   * @param offset sequence offset and first length
   * @param width number of vertices per column
   * @param cyclic whether the strip closes into a cylinder
   */
  protected StripMatchingTriangle(final int offset, final int width, final boolean cyclic) {
    super(offset, offset, 0, n -> width * (n + offset) / 2 + 1);
    mWidth = width;
    mStates = 1 << width;
    mCyclic = cyclic;
    for (int a = 0; a < mStates; ++a) {
      final List<Polynomial<Z>> transfer = new ArrayList<>();
      for (int b = 0; b < mStates; ++b) {
        transfer.add((a & b) == 0 ? within(a | b, 0).shift(Integer.bitCount(b)) : RING.zero());
      }
      mTransfer.add(transfer);
    }
    for (int a = 0; a < (cyclic ? mStates : 1); ++a) {
      final List<Polynomial<Z>> initial = new ArrayList<>();
      for (int b = 0; b < mStates; ++b) {
        initial.add(a == b ? RING.one() : RING.zero());
      }
      mPower.add(initial);
    }
  }

  private Polynomial<Z> within(final int occupied, final int r) {
    if (r >= mWidth - 1) {
      return RING.one();
    }
    Polynomial<Z> p = within(occupied, r + 1);
    if ((occupied & (3 << r)) == 0) {
      p = RING.add(p, within(occupied, r + 2).shift(1));
    }
    return p;
  }

  private Polynomial<Z> advance() {
    final List<List<Polynomial<Z>>> product = new ArrayList<>();
    for (final List<Polynomial<Z>> state : mPower) {
      final List<Polynomial<Z>> row = new ArrayList<>();
      for (int b = 0; b < mStates; ++b) {
        Polynomial<Z> sum = RING.zero();
        for (int a = 0; a < mStates; ++a) {
          sum = RING.add(sum, RING.multiply(state.get(a), mTransfer.get(a).get(b)));
        }
        row.add(sum);
      }
      product.add(row);
    }
    mPower = product;
    Polynomial<Z> row = RING.zero();
    for (int a = 0; a < mPower.size(); ++a) {
      row = RING.add(row, mPower.get(a).get(mCyclic ? a : 0));
    }
    return row;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mRows.get(n).coeff(k);
  }
}
