package irvine.oeis;

import irvine.math.MemoryFunctionInt2;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Distributions of order violations in binary heaps labeled with zeros and ones.
 * @author Gregory Morse
 */
public class BitHeapDefects extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final boolean mAncestors;
  private final int mLimit;
  private int mN = -1;
  private int mK = 0;
  private Polynomial<Z> mRow = RING.zero();

  /**
   * Construct the distribution.
   * @param ancestors count all ancestors rather than just the parent
   * @param limit maximum number of defects retained
   */
  public BitHeapDefects(final boolean ancestors, final int limit) {
    mAncestors = ancestors;
    mLimit = limit;
  }

  private final MemoryFunctionInt2<Polynomial<Z>> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Polynomial<Z> compute(final int n, final int zeros) {
      if (n == 0) {
        return RING.one();
      }
      final int g = Integer.highestOneBit(n) / 2;
      final int left = n == 1 ? 0 : g - 1 + Math.min(g, n - 2 * g + 1);
      final int right = n - 1 - left;
      // A zero adds one zero ancestor for both children. A one creates
      // one defect per zero ancestor currently in scope.
      final int z = mAncestors ? zeros : 0;
      final Polynomial<Z> zero = RING.multiply(get(left, z + 1), get(right, z + 1), mLimit);
      if (zeros > mLimit) {
        return zero;
      }
      return RING.add(zero, RING.multiply(get(left, z), get(right, z), mLimit - zeros).shift(zeros));
    }
  };

  /**
   * Distribution for a tree of a given size.
   * @param n number of nodes
   * @return generating polynomial by number of defects
   */
  public Polynomial<Z> row(final int n) {
    return mCounts.get(n, 0);
  }

  @Override
  public Z next() {
    if (mK > mRow.degree()) {
      mRow = row(++mN);
      mK = 0;
    }
    return mRow.coeff(mK++);
  }
}
