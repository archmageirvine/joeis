package irvine.oeis.a325;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A325800 Numbers whose sum of prime indices is equal to the number of distinct subset-sums of their prime indices.
 * @author Gregory Morse
 */
public class A325800 extends Sequence1 {

  private static final class Candidate {
    private final Z mHeinz;
    private final long mWeight;
    private final long mLast;
    private final Z mValue;

    private Candidate(final Z heinz, final long weight, final long last) {
      mHeinz = heinz;
      mWeight = weight;
      mLast = last;
      mValue = heinz.multiply(Functions.PRIME.z(weight + 2));
    }
  }

  private final PriorityQueue<Candidate> mQueue = new PriorityQueue<>(Comparator.comparing(c -> c.mValue));

  /** Construct the sequence. */
  public A325800() {
    mQueue.add(new Candidate(Z.ONE, 0, 1));
  }

  @Override
  public Z next() {
    // Exactly one sum is missing. By complement it is the half-weight;
    // if the complete prefix weighs w, that missing sum is w+1.
    // The remaining weight is therefore w+2, a single part.
    // Grow the complete prefixes in nondecreasing part order.
    final Candidate c = mQueue.remove();
    for (long j = c.mLast; j <= c.mWeight + 1; ++j) {
      mQueue.add(new Candidate(c.mHeinz.multiply(Functions.PRIME.z(j)), c.mWeight + j, j));
    }
    return c.mValue;
  }
}
