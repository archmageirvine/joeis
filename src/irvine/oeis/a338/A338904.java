package irvine.oeis.a338;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A338904 Irregular triangle read by rows where row n lists all semiprimes whose prime indices sum to n.
 * @author Gregory Morse
 */
public class A338904 extends AbstractSequence {

  private final boolean mSquareFree;
  private int mN;
  private int mK;
  private Z[] mRow = new Z[0];

  /**
   * Construct the array.
   * @param offset first sum
   * @param squareFree require distinct prime factors
   */
  protected A338904(final int offset, final boolean squareFree) {
    super(offset);
    mSquareFree = squareFree;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A338904() {
    this(2, false);
  }

  /**
   * Semiprimes with a given sum of prime indices.
   * @param n sum
   * @param squareFree require distinct primes
   * @return the products in increasing order
   */
  public static Z[] row(final int n, final boolean squareFree) {
    final Z[] r = new Z[(squareFree ? n - 1 : n) / 2];
    for (int k = 1; k <= r.length; ++k) {
      r[k - 1] = Functions.PRIME.z(k).multiply(Functions.PRIME.z(n - k));
    }
    Arrays.sort(r);
    return r;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = row(++mN, mSquareFree);
      mK = 0;
    }
    return mRow[mK++];
  }
}
