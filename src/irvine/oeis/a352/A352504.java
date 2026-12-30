package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005179;

/**
 * A352504 Numbers k &gt; 1 such that log(A005179(k))/k is a record low.
 * @author Gregory Morse
 */
public class A352504 extends Sequence1 {

  private final A005179 mLeast = new A005179();

  private int mN = 1;
  private long mRecord = 1;
  private long mBits = 1;
  private CR mBest = CR.ONE;

  @Override
  public Z next() {
    while (true) {
      mN = Math.incrementExact(mN);
      // The largest prime factor of n divides some exponent plus one.
      // Compare bounds in base 2 before evaluating the actual logarithm.
      if ((Functions.GPF.l(mN) - 1) * mRecord < mBits * mN) {
        final Z v = mLeast.a(mN);
        if ((v.bitLength() - 1L) * mRecord < mBits * mN) {
          final CR ratio = CR.valueOf(v).log().divide(mN);
          // No ties: scaling a nonempty exponent vector by t > 1 scales
          // tau by less than t for one exponent, more than t for two or more.
          if (ratio.compareTo(mBest) < 0) {
            mBest = ratio;
            mBits = v.bitLength();
            mRecord = mN;
            return Z.valueOf(mN);
          }
        }
      }
    }
  }
}
