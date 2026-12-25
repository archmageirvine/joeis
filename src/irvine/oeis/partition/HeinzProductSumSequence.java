package irvine.oeis.partition;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Heinz numbers of partitions having a prescribed difference between product and sum.
 * @author Gregory Morse
 */
public class HeinzProductSumSequence extends Sequence1 {

  private static final class Node {
    private final long mLast;
    private final Z mPrefix;
    private final Z mPrefixProduct;
    private final Z mPrefixSum;
    private final Z mHeinz;
    private final int mOnes;

    private Node(final long last, final Z prefix, final Z product, final Z sum, final int delta) {
      mLast = last;
      mPrefix = prefix;
      mPrefixProduct = product;
      mPrefixSum = sum;
      mOnes = product.multiply(last).subtract(sum).subtract(last).subtract(delta).intValueExact();
      mHeinz = prefix.multiply(Functions.PRIME.z(last)).shiftLeft(Math.max(0, mOnes));
    }
  }

  private final Queue<Node> mQueue = new PriorityQueue<>(Comparator.comparing(n -> n.mHeinz));
  private final int mDelta;
  private boolean mEmpty;

  /**
   * Construct the sequence, omitting singleton parts for difference zero.
   * @param delta desired product minus sum, either zero or one
   */
  protected HeinzProductSumSequence(final int delta) {
    mDelta = delta;
    mEmpty = delta == 1;
    mQueue.add(new Node(2, Z.THREE, Z.TWO, Z.TWO, delta));
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return Z.ONE;
    }
    while (true) {
      final Node n = mQueue.remove();
      // The parent either removes the final repeated part or decrements the final distinct part.
      // Both child steps increase the odd Heinz factor without decreasing the number of ones.
      mQueue.add(new Node(n.mLast + 1, n.mPrefix, n.mPrefixProduct, n.mPrefixSum, mDelta));
      final Z lastPrime = Functions.PRIME.z(n.mLast);
      mQueue.add(new Node(n.mLast, n.mPrefix.multiply(lastPrime),
        n.mPrefixProduct.multiply(n.mLast), n.mPrefixSum.add(n.mLast), mDelta));
      if (n.mPrefix.equals(lastPrime)) {
        // The equal two-part roots advance the smallest nonunit part.
        final long next = n.mLast + 1;
        mQueue.add(new Node(next, Functions.PRIME.z(next), Z.valueOf(next), Z.valueOf(next), mDelta));
      }
      if (n.mOnes >= 0) {
        return n.mHeinz;
      }
    }
  }
}
