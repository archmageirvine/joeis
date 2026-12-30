package irvine.oeis.a331;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001349;
import irvine.oeis.memory.MemorySequence;

/**
 * A331123 Triangular array read by rows.  T(n,k) is the number of simple unlabeled graphs with n vertices whose components belong to exactly k distinct isomorphism classes.
 * @author Gregory Morse
 */
public class A331123 extends AbstractSequence {

  private final MemorySequence mTypes;
  private int mN;
  private int mK = 0;

  /**
   * Construct a triangle for a given class of components.
   * @param offset first row
   * @param types number of component types starting at size 0
   */
  protected A331123(final int offset, final Sequence types) {
    super(offset);
    mTypes = MemorySequence.cachedSequence(types);
    mN = offset;
  }

  /** Construct the sequence. */
  public A331123() {
    this(1, new A001349());
  }

  /**
   * Choose the represented types and distribute the copies among them.
   * @param types available types of a single size
   * @param m number of components
   * @param k contribution to the column index
   * @return number of choices
   */
  protected Z ways(final Z types, final int m, final int k) {
    return Binomial.binomial(types, k).multiply(Binomial.binomial(m - 1, k - 1));
  }

  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int d) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      if (d == 0 || k > n) {
        return Z.ZERO;
      }
      Z sum = get(n, k, d - 1);
      for (int m = 1; m * d <= n; ++m) {
        for (int j = 1; j <= Math.min(k, m); ++j) {
          sum = sum.add(ways(mTypes.a(d), m, j).multiply(get(n - m * d, k - j, d - 1)));
        }
      }
      return sum;
    }
  };

  @Override
  public Z next() {
    if (mN == 0) {
      ++mN;
      return Z.ONE;
    }
    final Z t = mCounts.get(mN, ++mK, mN);
    if (!t.isZero()) {
      return t;
    }
    mK = 1;
    ++mN;
    return mCounts.get(mN, mK, mN);
  }
}
