package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Recover a unit-constant power series from the coefficients of its logarithmic derivative.
 * @author Gregory Morse
 */
public class LogDerivativeTransform extends MemorySequence {

  private final Sequence mSource;
  private final List<Z> mDerivative = new ArrayList<>();

  /**
   * Construct the transform, returning the constant coefficient first.
   * @param source coefficients of the logarithmic derivative, starting at degree zero
   */
  public LogDerivativeTransform(final Sequence source) {
    mSource = source;
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    if (n == 0) {
      return Z.ONE;
    }
    mDerivative.add(mSource.next());
    Z total = Z.ZERO;
    for (int j = 0; j < n; ++j) {
      total = total.add(mDerivative.get(j).multiply(a(n - j - 1)));
    }
    final Z[] qr = total.divideAndRemainder(Z.valueOf(n));
    if (!qr[1].isZero()) {
      throw new ArithmeticException("Nonintegral series coefficient");
    }
    return qr[0];
  }
}
