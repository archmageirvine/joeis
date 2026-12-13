package irvine.oeis.a124;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A124010 Triangle in which first row is 0, n-th row (n&gt;1) lists the exponents of distinct prime factors ("ordered prime signature") in the prime factorization of n.
 * @author Gregory Morse
 */
public class A124010 extends AbstractSequence {

  private long mN;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  /** Construct the sequence. */
  public A124010() {
    this(1);
  }

  /**
   * Set the first row and flat offset.
   * @param offset first row and term index
   */
  protected A124010(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  /**
   * Compute the row for an integer.
   * @param n number to factor
   * @return row, where an empty row is printed as 0
   */
  protected Z[] row(final long n) {
    return Arrays.stream(FactorUtils.primeSignature(Z.valueOf(n))).mapToObj(Z::valueOf).toArray(Z[]::new);
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = row(++mN);
      mK = 0;
      if (mRow.length == 0) {
        return Z.ZERO;
      }
    }
    return mRow[mK++];
  }
}
