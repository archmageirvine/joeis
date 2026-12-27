package irvine.oeis.transform;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Coefficients of exp(sum b(n)*x^n/n) for n starting at 1.
 * @author Gregory Morse
 */
public class FromLogDerivative extends Sequence0 {

  private final Sequence mSource;
  private final ArrayList<Z> mInput = new ArrayList<>();
  private final ArrayList<Z> mOutput = new ArrayList<>();

  /**
   * Construct the transform with a source beginning at b(1).
   * @param source logarithmic derivative coefficients
   */
  protected FromLogDerivative(final Sequence source) {
    mSource = source;
  }

  @Override
  public Z next() {
    final int n = mOutput.size();
    if (n == 0) {
      mOutput.add(Z.ONE);
      return Z.ONE;
    }
    mInput.add(mSource.next());
    Z sum = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(mInput.get(k).multiply(mOutput.get(n - 1 - k)));
    }
    final Z result = sum.divide(n);
    mOutput.add(result);
    return result;
  }
}
