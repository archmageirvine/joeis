package irvine.oeis.a195;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A195069 Numbers k such that (number of prime factors of k counted with multiplicity) less (number of distinct prime factors of k) = 10.
 * @author Gregory Morse
 */
public class A195069 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mExtra = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> 1L << (e - 1));
  private long mStart = 1 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mExtra.sieve(mStart, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      if (mExtra.value(k) == 1L << 10) {
        return Z.valueOf(mStart + k);
      }
    }
  }

  /** Construct the sequence. */
  public A195069() {
    super();
  }
}
