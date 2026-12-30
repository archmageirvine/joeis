package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a359.A359614;

/**
 * A364229 a(n) is the number of n X n nonsingular Hermitian Toeplitz matrices using all the integers 1, 2, ..., n and with all off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A364229 extends Sequence1 {

  private final boolean mUseCache;
  private int mN = 0;

  /** Construct the sequence. */
  public A364229() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A364229(final boolean useCache) {
    mUseCache = useCache;
  }

  @Override
  public Z next() {
    return A359614.ranks(++mN, mUseCache)[mN];
  }
}
