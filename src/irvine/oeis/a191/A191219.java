package irvine.oeis.a191;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A191219 Positive integers k such that n=k*(2*k-1) satisfies: sigma(n) congruent to 2 modulo 4.
 * @author Gregory Morse
 */
public class A191219 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 15;
  private final SegmentedMultiplicativeSieve mLeft = SegmentedMultiplicativeSieve.sigma(BLOCK_SIZE);
  private final SegmentedMultiplicativeSieve mRight = SegmentedMultiplicativeSieve.sigma(2 * BLOCK_SIZE);
  private long mStart = 1 - 2L * BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, 2L * BLOCK_SIZE);
        mLeft.sieve(mStart, 2);
        mRight.sieve(Math.subtractExact(Math.multiplyExact(mStart, 2), 1), 2);
        mIndex = 0;
      }
      final int k = mIndex++;
      // Even inputs give a divisor sum divisible by 4, since 2*k-1 is then 3 mod 4.
      if (((mLeft.value(k) % 4) * (mRight.value(2 * k) % 4)) % 4 == 2) {
        return Z.valueOf(mStart + 2L * k);
      }
    }
  }

  /** Construct the sequence. */
  public A191219() {
    super();
  }
}
