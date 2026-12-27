package irvine.oeis.a219;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A219666 The infinite trunk of factorial expansion beanstalk. The only infinite sequence such that a(n-1) = a(n) - sum of digits in factorial expansion of a(n).
 * @author Gregory Morse
 */
public class A219666 extends Sequence0 {

  private final Deque<Z> mBlock = new ArrayDeque<>();
  private final boolean mReverse;
  private Z mEnd = Z.ZERO;
  private int mN = 1;

  protected A219666(final boolean reverse) {
    mReverse = reverse;
    mBlock.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A219666() {
    this(false);
  }

  @Override
  public Z next() {
    if (mBlock.isEmpty()) {
      // The parent map is nondecreasing and sends n! to n!-1.
      final Z lower = mEnd.add(1);
      mEnd = lower.multiply(++mN).subtract(1);
      for (Z k = mEnd; k.compareTo(lower) >= 0; k = k.subtract(FactorialDigitArithmetic.sum(k))) {
        mBlock.add(k);
      }
    }
    return mReverse ? mBlock.removeFirst() : mBlock.removeLast();
  }
}
