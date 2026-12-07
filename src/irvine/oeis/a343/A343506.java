package irvine.oeis.a343;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.FactorialFractions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A343506 Numbers k such that the largest digit in the factorial base expansion of 1/k is 1.
 * @author Gregory Morse
 */
public class A343506 extends Sequence1 {

  private static final class Prefix {
    private final long mRadix;
    private final Z mScale;
    private final Z mNumerator;

    private Prefix(final long radix, final Z scale, final Z numerator) {
      mRadix = radix;
      mScale = scale;
      mNumerator = numerator;
    }
  }

  private final Deque<Prefix> mPending = new ArrayDeque<>();
  private boolean mFirst = true;
  private long mWidth = 1;
  private Z mFactorial = Z.ONE;
  private Z mSmallestDenominator = Z.TWO;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    while (true) {
      if (mPending.isEmpty()) {
        mSmallestDenominator = mFactorial.add(1);
        mFactorial = mFactorial.multiply(++mWidth);
        mPending.push(new Prefix(mWidth, mFactorial, Z.ONE));
      }
      final Prefix p = mPending.pop();
      // The unfilled suffix is bounded by 1/(k*k!). Invert the interval.
      final Z upper = p.mScale.divide(p.mNumerator);
      final Z denominator = p.mNumerator.multiply(p.mRadix).add(1);
      final Z lower = p.mScale.multiply(p.mRadix).add(denominator).subtract(1).divide(denominator).max(mSmallestDenominator);
      final int compare = lower.compareTo(upper);
      if (compare == 0) {
        if (FactorialFractions.binaryReciprocal(upper)) {
          return upper;
        }
      } else if (compare < 0) {
        final long radix = p.mRadix + 1;
        final Z scale = p.mScale.multiply(radix);
        final Z num = p.mNumerator.multiply(radix);
        // The larger reciprocal (digit 1) has the smaller denominator.
        mPending.push(new Prefix(radix, scale, num));
        mPending.push(new Prefix(radix, scale, num.add(1)));
      }
    }
  }
}
