package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A161576 a(1)=1. a(n) = the smallest integer &gt; a(n-1) such that d(a(n)) &gt; d(n), where d(n) = the number of divisors of n.
 * @author Gregory Morse
 */
public class A161576 extends Sequence1 {

  private final int mIncrement;
  private long mN;
  private long mLast;

  /**
   * Construct the sequence.
   * @param first initial term
   * @param increment minimum excess divisor count
   */
  protected A161576(final long first, final int increment) {
    mLast = first;
    mIncrement = increment;
  }

  /** Construct the sequence. */
  public A161576() {
    this(1, 1);
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      final long target = Functions.SIGMA0.l(mN) + mIncrement;
      while (Functions.SIGMA0.l(++mLast) < target) {
        // Keep searching.
      }
    }
    return Z.valueOf(mLast);
  }
}
