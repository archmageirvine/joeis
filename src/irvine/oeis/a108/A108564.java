package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * A108564 a(0) = 0, a(1) = 1, a(2) = 1, a(3) = 2, a(4) = 4, for n&gt;3: a(n+1) = SORT[a(n) + a(n-1) + a(n-2) + a(n-3)], where SORT places digits in ascending order and deletes 0's.
 * @author Gregory Morse
 */
public class A108564 extends Sequence0 {

  private final int mLength;
  private final Deque<Z> mWindow = new ArrayDeque<>();
  private Z mSum = Z.ZERO;
  private int mN = 0;

  /**
   * Construct the sorted recurrence.
   * @param length number of terms in each sum
   */
  protected A108564(final int length) {
    mLength = length;
  }

  /** Construct the sequence. */
  public A108564() {
    this(4);
  }

  @Override
  public Z next() {
    final Z value = mN == 0 ? Z.ZERO : mN < mLength ? Z.TWO.pow(Math.max(0, mN - 2))
      : Functions.DIGIT_SORT_ASCENDING.z(10, mSum);
    ++mN;
    mWindow.addLast(value);
    mSum = mSum.add(value);
    if (mWindow.size() > mLength) {
      mSum = mSum.subtract(mWindow.removeFirst());
    }
    return value;
  }
}
