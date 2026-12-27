package irvine.oeis.a110;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A110632 Every 6th term of A083946 starting from position 0.
 * @author Gregory Morse
 */
public class A110632 extends Sequence0 {

  private final int mRoot;
  private final int mStride;
  private final List<Integer> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();

  /**
   * Construct a subsequence of the least positive coefficients of an integral power.
   * @param root root degree
   * @param stride spacing between returned coefficients
   */
  protected A110632(final int root, final int stride) {
    mRoot = root;
    mStride = stride;
  }

  /** Construct the sequence. */
  public A110632() {
    this(6, 6);
  }

  private void step() {
    // A = B^m implies A' B = m A B'. Thus m*b(n) = a(n) + sum/n.
    final int n = mA.size();
    Z sum = Z.ZERO;
    for (int i = 1; i < n; ++i) {
      sum = sum.add(mB.get(n - i).multiply((i - (long) mRoot * (n - i)) * mA.get(i)));
    }
    final Z t = sum.divide(n);
    final int a = mRoot - t.mod(Z.valueOf(mRoot)).intValueExact();
    mA.add(a);
    mB.add(t.add(a).divide(mRoot));
  }

  @Override
  public Z next() {
    if (mA.isEmpty()) {
      mA.add(1);
      mB.add(Z.ONE);
    } else {
      for (int k = 0; k < mStride; ++k) {
        step();
      }
    }
    return Z.valueOf(mA.get(mA.size() - 1));
  }
}
