package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts compositions by the parity of the multiplicity of their first part.
 * @author Gregory Morse
 */
public class CompositionFirstPartParitySequence extends Sequence1 {

  private final boolean mEven;
  private final List<List<Z>> mRows = new ArrayList<>();
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param even whether to count even multiplicities rather than odd ones
   */
  public CompositionFirstPartParitySequence(final boolean even) {
    mEven = even;
  }

  private static Z coefficient(final List<Z> row, final int n) {
    return n < 0 ? Z.ZERO : row.get(n);
  }

  @Override
  public Z next() {
    ++mN;
    Z total = Z.ZERO;
    for (int m = 1; m <= mN / 2; ++m) {
      if (mRows.size() < m) {
        mRows.add(new ArrayList<>());
      }
      final List<Z> row = mRows.get(m - 1);
      final int j = mN - 2 * m;
      // First part m and an odd number of further copies give
      // x^(2m)(1-x)^2 / ((1-2x)(1-2x+2x^m-2x^(m+1))).
      final Z numerator = j == 0 || j == 2 ? Z.ONE : j == 1 ? Z.TWO.negate() : Z.ZERO;
      final Z z = numerator.add(coefficient(row, j - 1).shiftLeft(2))
        .subtract(coefficient(row, j - 2).shiftLeft(2))
        .subtract(coefficient(row, j - m).multiply2())
        .add(coefficient(row, j - m - 1).multiply(6))
        .subtract(coefficient(row, j - m - 2).shiftLeft(2));
      row.add(z);
      total = total.add(z);
    }
    return mEven ? total : Z.ONE.shiftLeft(mN - 1).subtract(total);
  }
}
