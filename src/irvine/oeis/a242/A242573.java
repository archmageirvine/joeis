package irvine.oeis.a242;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A242573 a(n) = [x^n] G(n-1,x) where G(n,x) is the n-th iteration of G(1,x) = x/(1-x+x^2), so that G(n,x) = G(n-1, G(1,x)) with G(0,x)=x.
 * @author Gregory Morse
 */
public class A242573 extends MemoryFunctionInt2Sequence<Z> {

  private final List<Z[]> mPowers = new ArrayList<>();
  private final int mShift;
  private int mN = 0;

  A242573(final int shift) {
    super(1);
    mShift = shift;
    mPowers.add(new Z[] {Z.ONE});
  }

  /** Construct the sequence. */
  public A242573() {
    this(-1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 1 ? Z.ONE : Z.ZERO;
    }
    // Substitute x/(1-x+x^2) in the preceding iterate.
    Z sum = Z.ZERO;
    for (int i = 1; i <= n; ++i) {
      sum = sum.add(mPowers.get(n)[i].multiply(get(i, k - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    // Build row n of [x^n] (x/(1-x+x^2))^i.
    final Z[] prev = mPowers.get(mN++);
    final Z[] row = new Z[mN + 1];
    row[0] = Z.ZERO;
    for (int i = 1; i < mN; ++i) {
      row[i] = prev[i - 1].add(prev[i]);
      if (i <= mN - 2) {
        row[i] = row[i].subtract(mPowers.get(mN - 2)[i]);
      }
    }
    row[mN] = Z.ONE;
    mPowers.add(row);
    return get(mN, mN + mShift);
  }
}
