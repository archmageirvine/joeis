package irvine.oeis.a212;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.a124.A124010;

/**
 * A212171 Prime signature of n (nonincreasing version): row n of table lists positive exponents in canonical prime factorization of n, in nonincreasing order.
 * @author Gregory Morse
 */
public class A212171 extends A124010 {

  private final int mMin;

  /** Construct the sequence. */
  public A212171() {
    this(2, 1);
  }

  /**
   * Choose the first row and smallest exponent to keep.
   * @param offset first row and term index
   * @param min minimum exponent
   */
  protected A212171(final int offset, final int min) {
    super(offset);
    mMin = min;
  }

  @Override
  protected Z[] row(final long n) {
    final int[] e = FactorUtils.sortedPrimeSignature(Z.valueOf(n));
    int first = 0;
    while (first < e.length && e[first] < mMin) {
      ++first;
    }
    final Z[] row = new Z[e.length - first];
    for (int k = 0; k < row.length; ++k) {
      row[k] = Z.valueOf(e[e.length - 1 - k]);
    }
    return row;
  }
}
