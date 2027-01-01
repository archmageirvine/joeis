package irvine.oeis.a110;

import irvine.math.function.Function1;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A110173 Least k such that phi(n) = phi(k) + phi(n-k) for 0&lt;k&lt;n, or 0 if there is no such k, where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A110173 extends Sequence1 {

  private final DynamicLongArray mValues = new DynamicLongArray();
  private final Function1 mFunction;
  private final boolean mFirst;
  private final boolean mOrdered;
  private int mN = 0;

  protected A110173(final Function1 function, final boolean first, final boolean ordered) {
    mFunction = function;
    mFirst = first;
    mOrdered = ordered;
  }

  /** Construct the sequence. */
  public A110173() {
    this(Functions.PHI, true, false);
  }

  @Override
  public Z next() {
    final long target = mFunction.l(++mN);
    mValues.set(mN, target);
    int count = 0;
    for (int k = 1; k <= mN / 2; ++k) {
      if (mValues.get(k) + mValues.get(mN - k) == target) {
        if (mFirst) {
          return Z.valueOf(k);
        }
        count += mOrdered && k != mN - k ? 2 : 1;
      }
    }
    return Z.valueOf(count);
  }
}
