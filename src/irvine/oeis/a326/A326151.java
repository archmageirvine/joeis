package irvine.oeis.a326;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326151 Numbers whose product of prime indices is twice their sum of prime indices.
 * @author Gregory Morse
 */
public class A326151 extends Sequence1 {

  private static final class Candidate {
    private final long[] mParts;
    private final boolean mExact;
    private final Z mBound;

    private Candidate(final long[] parts) {
      mParts = parts;
      Z p = Z.ONE;
      Z s = Z.ZERO;
      Z h = Z.ONE;
      for (final long part : parts) {
        p = p.multiply(part);
        s = s.add(part);
        h = h.multiply(Functions.PRIME.z(part));
      }
      final Z ones = p.divide2().subtract(s);
      mExact = p.isEven() && ones.signum() >= 0;
      mBound = ones.signum() <= 0 ? h : h.shiftLeft(ones.longValueExact());
    }
  }

  private final PriorityQueue<Candidate> mQueue = new PriorityQueue<>(Comparator.comparing(c -> c.mBound));

  /** Construct the sequence. */
  public A326151() {
    // Neither a singleton > 1 nor a pair containing 2 can be extended by ones.
    mQueue.add(new Candidate(new long[] {3, 3}));
    mQueue.add(new Candidate(new long[] {2, 2, 2}));
  }

  private void offerIncreased(final long[] parts, final int from) {
    final long[] next = parts.clone();
    for (int j = from; j < next.length; ++j) {
      ++next[j];
    }
    mQueue.add(new Candidate(next));
  }

  private void extend(final long[] parts) {
    final int last = parts.length - 1;
    offerIncreased(parts, last);
    if (parts.length == 2) {
      if (parts[0] == parts[1]) {
        offerIncreased(parts, 0);
      }
    } else {
      final long[] next = Arrays.copyOf(parts, parts.length + 1);
      next[last + 1] = parts[last];
      mQueue.add(new Candidate(next));
      if (parts.length == 3 && parts[1] == parts[2]) {
        offerIncreased(parts, 1);
        if (parts[0] == parts[1]) {
          offerIncreased(parts, 0);
        }
      }
    }
  }

  @Override
  public Z next() {
    // The non-one parts fix the number of ones as product/2 minus sum.
    // The lower bound obtained by rounding down and then clamping this
    // count at zero strictly increases along each of the tree edges.
    while (true) {
      final Candidate c = mQueue.remove();
      extend(c.mParts);
      if (c.mExact) {
        return c.mBound;
      }
    }
  }
}
