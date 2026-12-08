package irvine.oeis.a354;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.RecordSequence;
import irvine.oeis.Sequence0;

/**
 * A354710 Record values of A009101 applied to the product of the decimal digits of n.
 * @author Gregory Morse
 */
public class A354710 extends RecordSequence {

  /** Construct the sequence. */
  public A354710() {
    super(0, new FixedPoints(), false);
  }

  private static final class FixedPoints extends Sequence0 {
    private final PriorityQueue<Z> mCandidates = new PriorityQueue<>();
    private final Set<Z> mSeen = new HashSet<>();
    {
      for (int d = 0; d < 10; ++d) {
        mCandidates.add(Z.valueOf(d));
      }
    }

    @Override
    public Z next() {
      while (true) {
        final Z n = mCandidates.remove();
        if (n.compareTo(Z.TWO) >= 0) {
          // A digit product > 1 first occurs at a sorted word with no 0 or 1.
          for (long d = n.mod(10); d < 10; ++d) {
            mCandidates.add(n.multiply(10).add(d));
          }
        }
        Z value = Functions.DIGIT_PRODUCT.z(n);
        if (mSeen.add(value)) {
          while (!Predicates.DIGIT_CONTAINS_ZERO.is(value)) {
            value = value.add(Functions.DIGIT_PRODUCT.z(value));
          }
          return value;
        }
      }
    }
  }
}
