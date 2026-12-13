package irvine.oeis.a381;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A381178 Irregular triangle read by rows, where row n lists the elements of the multiset of bases and exponents (including exponents = 1) in the prime factorization of n.
 * @author Gregory Morse
 */
public class A381178 extends Sequence2 {

  static Z[] sortedFactorValues(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] row = new Z[2 * fs.omega()];
    int k = 0;
    for (final Z p : fs.toZArray()) {
      row[k++] = p;
      row[k++] = Z.valueOf(fs.getExponent(p));
    }
    Arrays.sort(row);
    return row;
  }

  private final boolean mDistinct;
  private long mN = 1;
  private int mK = 0;
  private Z[] mRow = new Z[0];

  /** Construct the sequence. */
  public A381178() {
    this(false);
  }

  /**
   * Choose whether to retain repeated elements.
   * @param distinct whether to list the set instead of the multiset
   */
  protected A381178(final boolean distinct) {
    mDistinct = distinct;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = sortedFactorValues(++mN);
      mK = 0;
    }
    final Z term = mRow[mK++];
    if (mDistinct) {
      while (mK < mRow.length && term.equals(mRow[mK])) {
        ++mK;
      }
    }
    return term;
  }
}
