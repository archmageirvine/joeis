package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A234808 a(n) = |{0 &lt; k &lt; n: p = k + phi(n-k) and 2*n - p are both prime}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A234808 extends Sequence1 {

  private final DynamicLongArray mDiff = new DynamicLongArray();
  private final boolean mSymmetric;
  private int mN = 0;

  protected A234808(final boolean symmetric) {
    mSymmetric = symmetric;
  }

  /** Construct the sequence. */
  public A234808() {
    this(true);
  }

  @Override
  public Z next() {
    ++mN;
    mDiff.set(mN, mN - Functions.PHI.l(mN));
    int count = 0;
    for (int j = 1; j < mN; ++j) {
      // With j = n - k, the first candidate is n - (j - phi(j)).
      final long d = mDiff.get(j);
      if (Predicates.PRIME.is(mN - d) && Predicates.PRIME.is(mSymmetric ? mN + d : 2 * d + 1)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
