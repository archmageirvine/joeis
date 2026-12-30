package irvine.oeis.a339;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A339938 Odd non-coreful abundant numbers: the odd terms of A308127.
 * @author Gregory Morse
 */
public class A339938 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK_SIZE);
  private final SegmentedMultiplicativeSieve mCore = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> {
    long sum = 0;
    for (long j = 0; j < e; ++j) {
      sum = Math.multiplyExact(p, Math.addExact(1, sum));
    }
    return sum;
  });
  private long mN = -1;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      mN += 2;
      if (mIndex == BLOCK_SIZE) {
        mSigma.sieve(mN, 2);
        mCore.sieve(mN, 2);
        mIndex = 0;
      }
      final int k = mIndex++;
      if (mSigma.value(k) - mCore.value(k) > mN) {
        return Z.valueOf(mN);
      }
    }
  }
}
