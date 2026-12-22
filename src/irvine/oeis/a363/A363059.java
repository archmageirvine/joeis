package irvine.oeis.a363;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A363059 Numbers k such that the number of divisors of k^2 equals the number of divisors of phi(k), where phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A363059 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK_SIZE);
  private final SegmentedMultiplicativeSieve mSquareCounts = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> 2 * e + 1);
  private long mStart = 1 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mPhi.sieve(mStart, 1);
        mSquareCounts.sieve(mStart, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      final long f = mPhi.value(k);
      final long root = Functions.SQRT.l(f);
      // Since tau(n^2) is odd, phi(n) must be a square.
      if (root * root == f && Functions.SIGMA0.l(f) == mSquareCounts.value(k)) {
        return Z.valueOf(mStart + k);
      }
    }
  }

  /** Construct the sequence. */
  public A363059() {
    super();
  }
}
