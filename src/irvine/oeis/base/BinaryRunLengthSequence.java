package irvine.oeis.base;

import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;

/**
 * Replace the length of each run in the binary representation of the index.
 * @author Gregory Morse
 */
public class BinaryRunLengthSequence extends RunsBaseSequence {

  private final IntUnaryOperator mFirst;
  private final IntUnaryOperator mOnes;
  private final IntUnaryOperator mZeros;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param first replacement for the first run, or null to treat it like the other runs of ones
   * @param ones replacement for runs of ones
   * @param zeros replacement for runs of zeros
   */
  protected BinaryRunLengthSequence(final int offset, final IntUnaryOperator first,
                                    final IntUnaryOperator ones, final IntUnaryOperator zeros) {
    super(offset);
    mFirst = first;
    mOnes = ones;
    mZeros = zeros;
  }

  @Override
  public Z next() {
    mK = mK.add(1);
    if (mK.isZero()) {
      return Z.ZERO;
    }
    final int[] runs = getRunLengths(mK, 2);
    Z result = Z.ZERO;
    for (int k = 0; k < runs.length; ++k) {
      final boolean one = (k & 1) == 0;
      final IntUnaryOperator map = k == 0 && mFirst != null ? mFirst : one ? mOnes : mZeros;
      final int len = map.applyAsInt(runs[k]);
      result = result.shiftLeft(len);
      if (one) {
        result = result.add(Z.ONE.shiftLeft(len).subtract(1));
      }
    }
    return result;
  }
}
