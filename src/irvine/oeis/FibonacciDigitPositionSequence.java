package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a000.A000045;

/**
 * First Fibonacci indices or values with a specified decimal digit at each position.
 * The units position is zero and leading zeros are not counted.
 * @author Gregory Morse
 */
public class FibonacciDigitPositionSequence extends Sequence0 {

  private final char mDigit;
  private final boolean mValue;
  private final Sequence mFibonacci = new A000045();
  private final List<Z> mFirst = new ArrayList<>();
  private long mIndex = -1;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param digit required decimal digit
   * @param value true to return the Fibonacci value rather than its index
   */
  protected FibonacciDigitPositionSequence(final int digit, final boolean value) {
    mDigit = (char) ('0' + digit);
    mValue = value;
  }

  @Override
  public Z next() {
    ++mN;
    while (mN >= mFirst.size() || mFirst.get(mN) == null) {
      final Z f = mFibonacci.next();
      ++mIndex;
      final String decimal = f.toString();
      for (int p = mN; p < decimal.length(); ++p) {
        if (p == mFirst.size()) {
          mFirst.add(null);
        }
        if (mFirst.get(p) == null && decimal.charAt(decimal.length() - 1 - p) == mDigit) {
          mFirst.set(p, mValue ? f : Z.valueOf(mIndex));
        }
      }
    }
    return mFirst.get(mN);
  }
}
