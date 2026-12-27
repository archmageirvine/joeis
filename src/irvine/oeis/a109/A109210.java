package irvine.oeis.a109;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A109210 In the decimal expansion of Pi, positions of first digit of subsequences with total sum = 100.
 * @author Gregory Morse
 */
public class A109210 extends Sequence1 {

  private final A000796 mPi = new A000796();
  private final Deque<Integer> mDigits = new ArrayDeque<>();
  private int mSum = 0;
  private long mStart = 0;

  protected long select(final long start, final int length) {
    return start;
  }

  @Override
  public Z next() {
    do {
      ++mStart;
      if (!mDigits.isEmpty()) {
        mSum -= mDigits.removeFirst();
      }
      while (mSum < 100) {
        final int digit = mPi.next().intValueExact();
        mDigits.addLast(digit);
        mSum += digit;
      }
    } while (mSum != 100);
    return Z.valueOf(select(mStart, mDigits.size()));
  }
}
