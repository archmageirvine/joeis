package irvine.oeis.a102;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a001.A001006;

/**
 * A102003 Triangle read by rows: T(n,k) is the number of ordered trees with n edges and having k branches of odd length (n&gt;=0, 0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A102003 extends Sequence0 {

  private final A001006 mMotzkin = new A001006();
  private final List<Z> mCounts = new ArrayList<>();
  private final boolean mEven;
  private int mN = -1;
  private int mK = 0;

  /**
   * Construct the branch triangle.
   * @param even count even rather than odd branches
   */
  protected A102003(final boolean even) {
    mEven = even;
    mCounts.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A102003() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mK > (mEven ? mN / 2 : mN)) {
      ++mN;
      mK = 0;
      if (mN == 0) {
        return Z.ONE;
      }
      mCounts.add(mMotzkin.next());
    }
    Z sum = Z.ZERO;
    for (int b = Math.max(1, mK); b <= mN; ++b) {
      // Suppress unary vertices, choose the marked branches and distribute extra pairs of edges.
      final int left = mN - (mEven ? b + mK : 2 * b - mK);
      if (left >= 0 && (left & 1) == 0) {
        sum = sum.add(mCounts.get(b).multiply(Binomial.binomial(b, mK)).multiply(Binomial.binomial(left / 2 + b - 1, b - 1)));
      }
    }
    return sum;
  }
}
