package irvine.oeis.a284;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A284571 Permutation of natural numbers: a(1) = 1, a(A005117(1+n)) = 2*a(n), a(A065642(1+n)) = 1 + 2*a(n).
 * @author Gregory Morse
 */
public class A284571 extends CachedSequence {

  private final Map<Integer, Integer> mLast = new HashMap<>();
  private final int mShift;
  private int mRank = 0;

  /**
   * Construct the permutation.
   * @param shift index shift in the prime-support branch
   */
  protected A284571(final int shift) {
    super(1);
    mShift = shift;
  }

  /** Construct the sequence. */
  public A284571() {
    this(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // Update the prefix state in order even when terms are requested out of order.
    while (values().size() < n - 1) {
      a(values().size() + 1);
    }
    if (n == 1) {
      return Z.valueOf(mShift);
    }
    // The first occurrence of each radical is squarefree; subsequent
    // occurrences are A065642 applied to the preceding occurrence.
    final Integer prev = mLast.put(Functions.RAD.i(n), n);
    if (prev != null) {
      return a(prev - mShift).multiply2().add(1);
    }
    ++mRank;
    return n == 2 && mShift == 0 ? Z.ONE : a(mRank).multiply2();
  }
}
