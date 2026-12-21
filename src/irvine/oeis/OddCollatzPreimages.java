package irvine.oeis;

import java.util.PriorityQueue;

import irvine.math.z.Z;

/**
 * Odd Collatz predecessors of an increasing sequence of odd integers greater than one.
 * @author Gregory Morse
 */
public class OddCollatzPreimages extends AbstractSequence {

  private final Sequence mSource;
  private final PriorityQueue<Z> mQueue = new PriorityQueue<>();
  private Z mNext;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param source increasing sequence of odd targets
   */
  protected OddCollatzPreimages(final int offset, final Sequence source) {
    super(offset);
    mSource = source;
    mNext = source.next();
  }

  @Override
  public Z next() {
    // For target t, solve 3x+1 = 2^k t, k >= 1. No unseen x is below (2t-1)/3.
    while (mQueue.isEmpty() || mNext.multiply2().compareTo(mQueue.peek().multiply(3).add(1)) <= 0) {
      final long r = mNext.mod(3);
      if (r != 0) {
        mQueue.add(mNext.multiply(r == 1 ? 4 : 2).subtract(1).divide(3));
      }
      mNext = mSource.next();
    }
    final Z x = mQueue.remove();
    // Increasing k by two gives the next solution for this target.
    mQueue.add(x.multiply(4).add(1));
    return x;
  }
}
