package irvine.oeis.a098;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A098869 Where A098018(k)=n.
 * @author Gregory Morse
 */
public class A098869 extends Sequence1 {

  private static final int BLOCK = 1 << 15;
  private final SegmentedMultiplicativeSieve mSieve = new SegmentedMultiplicativeSieve(BLOCK, (p, e) -> e == 1 ? -1 : 0);
  private final Map<Integer, Integer> mFirst = new HashMap<>();
  private final int mSign;
  private int mLimit;
  private int mN;

  protected A098869(final int sign) {
    mSign = sign;
  }

  /** Construct the sequence. */
  public A098869() {
    this(1);
  }

  private void extend() {
    final int limit = mLimit == 0 ? BLOCK : Math.multiplyExact(mLimit, 2);
    final int[] sums = new int[limit - mLimit];
    // Add mu(d-1) to each multiple of d in the new interval.
    for (int start = 1; start < limit; start += BLOCK) {
      mSieve.sieve(start, 1);
      for (int j = 0; j < BLOCK; ++j) {
        final int mu = (int) mSieve.value(j);
        if (mu != 0) {
          final int d = start + j + 1;
          for (long k = d - mLimit % d - 1; k < sums.length; k += d) {
            sums[(int) k] += mu;
          }
        }
      }
    }
    for (int k = 0; k < sums.length; ++k) {
      if (mSign * sums[k] >= mN) {
        mFirst.putIfAbsent(mSign * sums[k], mLimit + k + 1);
      }
    }
    mLimit = limit;
  }

  @Override
  public Z next() {
    ++mN;
    while (!mFirst.containsKey(mN)) {
      extend();
    }
    return Z.valueOf(mFirst.remove(mN));
  }
}
