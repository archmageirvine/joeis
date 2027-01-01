package irvine.oeis.a123;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A123090 a(1)=1. For n&gt;=2, a(n) = a(n-1) + (largest divisor of n which occurs among the earlier terms of the sequence).
 * @author Gregory Morse
 */
public class A123090 extends AbstractSequence {

  private final Set<Z> mSeen = new HashSet<>();
  private final boolean mPresent;
  private long mN;
  private Z mPrev;

  /**
   * Construct the sequence.
   * @param offset initial index
   * @param present whether the divisor must have occurred
   */
  protected A123090(final int offset, final boolean present) {
    super(offset);
    mN = offset;
    mPresent = present;
  }

  /** Construct the sequence. */
  public A123090() {
    this(1, true);
  }

  /**
   * Return the value to which the divisor is added.
   * @param n index
   * @param previous preceding term
   * @return starting value
   */
  protected Z start(final long n, final Z previous) {
    return previous;
  }

  @Override
  public Z next() {
    if (mPrev == null) {
      mPrev = Z.ONE;
    } else {
      ++mN;
      Z best = Z.ZERO;
      for (final Z d : Jaguar.factor(mN).divisors()) {
        if (d.compareTo(best) > 0 && mSeen.contains(d) == mPresent) {
          best = d;
        }
      }
      mPrev = start(mN, mPrev).add(best);
    }
    mSeen.add(mPrev);
    return mPrev;
  }
}
