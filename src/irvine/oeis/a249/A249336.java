package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a056.A056239;
import irvine.util.array.DynamicIntArray;

/**
 * A249336 a(1) = 1; for n&gt;1, a(n) = number of values k in range 1 .. n-1 such that {sum of prime indices in the prime factorization of a(k)} = {sum of prime indices in the prime factorization of a(n-1)}, both counted with multiplicity.
 * @author Gregory Morse
 */
public class A249336 extends Sequence1 {

  private final A056239 mWeight = new A056239();
  private final DynamicIntArray mWeights = new DynamicIntArray();
  private final DynamicIntArray mCounts = new DynamicIntArray();
  private int mNext;
  private boolean mFirst = true;

  /**
   * Construct with the specified second term.
   * @param second second term
   */
  protected A249336(final int second) {
    mNext = second;
    mCounts.increment(0);
  }

  /** Construct the sequence. */
  public A249336() {
    this(1);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    final int t = mNext;
    if (t > 1 && mWeights.get(t) == 0) {
      mWeights.set(t, mWeight.a(t).intValueExact());
    }
    mNext = mCounts.increment(mWeights.get(t));
    return Z.valueOf(t);
  }
}
