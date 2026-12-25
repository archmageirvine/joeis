package irvine.oeis.a297;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.LastBlockSize;

/**
 * A297924 Number of set partitions of [2n] in which the size of the last block is n.
 * @author Gregory Morse
 */
public class A297924 extends LambdaSequence {

  /** Construct the sequence. */
  public A297924() {
    super(0, new A297924.Counter()::count);
  }

  private static final class Counter {
    private final LastBlockSize mCounts = new LastBlockSize();

    private Z count(final long n) {
      return mCounts.count(Math.toIntExact(2 * n), Math.toIntExact(n));
    }
  }
}
