package irvine.oeis.a209;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A209930 Numbers n such that largest digit of all divisors of n is 1.
 * @author Gregory Morse
 */
public class A209930 extends Sequence1 {

  private final int mMax;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence.
   * @param max largest allowed digit
   */
  public A209930(final int max) {
    if (max < 1 || max > 9) {
      throw new IllegalArgumentException();
    }
    mMax = max;
  }

  /** Construct the sequence. */
  public A209930() {
    this(1);
  }

  private boolean accept(final Z n) {
    int max = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      max = Math.max(max, Functions.DIGIT_MAX.i(d));
      if (max > mMax) {
        return false;
      }
    }
    return max == mMax;
  }

  @Override
  public Z next() {
    while (true) {
      // The number itself must also use only digits 0 through mMax.
      mN = mN.add(1);
      final Z n = new Z(mN.toString(mMax + 1));
      if (accept(n)) {
        return n;
      }
    }
  }
}
