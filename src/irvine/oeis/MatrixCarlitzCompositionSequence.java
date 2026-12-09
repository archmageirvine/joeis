package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.InvertTransform;

/**
 * Counts matrix compositions with no equal consecutive columns.
 * @author Gregory Morse
 */
public class MatrixCarlitzCompositionSequence extends InvertTransform {

  private static class ColumnWeights extends Sequence0 {
    private final int mRows;
    private long mN = -1;

    ColumnWeights(final int rows) {
      mRows = rows;
    }

    @Override
    public Z next() {
      // Each column of weight d contributes x^d/(1+x^d).
      ++mN;
      Z result = Z.ZERO;
      for (long d = 1; d <= mN; ++d) {
        if (mN % d == 0) {
          final Z count = Binomial.binomial(d + mRows - 1, mRows - 1);
          result = (mN / d & 1) == 1 ? result.add(count) : result.subtract(count);
        }
      }
      return result;
    }
  }

  /**
   * Construct the sequence.
   * @param rows number of rows of the compositions
   */
  public MatrixCarlitzCompositionSequence(final int rows) {
    super(0, new ColumnWeights(rows));
  }
}
