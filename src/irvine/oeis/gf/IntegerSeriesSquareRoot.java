package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.function.Supplier;

import irvine.math.z.Z;

/**
 * Lazy integral square root with constant term one, by coefficient comparison.
 * @author Gregory Morse
 */
public class IntegerSeriesSquareRoot implements Supplier<Z> {

  private final ArrayList<Z> mCoeffs = new ArrayList<>();
  private final Supplier<Z> mSource;
  private final long mLinear;

  /**
   * Construct the square root of the input series plus a multiple of x.
   * @param source coefficients starting with the constant term
   * @param linear adjustment to the coefficient of x before taking the root
   */
  public IntegerSeriesSquareRoot(final Supplier<Z> source, final long linear) {
    mSource = source;
    mLinear = linear;
  }

  @Override
  public Z get() {
    final int n = mCoeffs.size();
    Z t = mSource.get();
    if (n == 0) {
      if (!Z.ONE.equals(t)) {
        throw new ArithmeticException("Expected constant term 1");
      }
    } else {
      if (n == 1) {
        t = t.add(mLinear);
      }
      Z sum = Z.ZERO;
      for (int k = 1; k < n - k; ++k) {
        sum = sum.add(mCoeffs.get(k).multiply(mCoeffs.get(n - k)));
      }
      t = t.subtract(sum.multiply2());
      if ((n & 1) == 0) {
        t = t.subtract(mCoeffs.get(n / 2).square());
      }
      if (t.isOdd()) {
        throw new ArithmeticException("Nonintegral square root coefficient at " + n);
      }
      t = t.divide2();
    }
    mCoeffs.add(t);
    return t;
  }
}
