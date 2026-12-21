package irvine.oeis.partition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.BiPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * Set partitions or permutations with restrictions on the multiplicity of each size.
 * @author Gregory Morse
 */
public class LabelledMultiplicitySequence extends Sequence0 {

  private final Sequence mSeq;
  private final int mStep;
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param step increment in the number of labels
   * @param cycles use cycles rather than blocks
   * @param allowed test a size and its positive multiplicity
   */
  public LabelledMultiplicitySequence(final int step, final boolean cycles, final BiPredicate<Integer, Integer> allowed) {
    mStep = step;
    mSeq = new EgfExponentialTransform(new Sequence1() {
      private final HashMap<Integer, List<Z>> mLogs = new HashMap<>();
      private int mN = 0;

      // For size k let F be the EGF of allowed multiplicities (including zero).
      // Compute j! [x^j] log F using F' = F (log F)'.
      private Z logarithm(final int k, final int j) {
        final List<Z> log = mLogs.computeIfAbsent(k, key -> new ArrayList<>());
        Z c = allowed.test(k, j) ? Z.ONE : Z.ZERO;
        Z choose = Z.ONE;
        for (int i = 1; i < j; ++i) {
          if (allowed.test(k, j - i)) {
            c = c.subtract(choose.multiply(log.get(i - 1)));
          }
          choose = choose.multiply(j - i).divide(i);
        }
        log.add(c);
        return c;
      }

      @Override
      public Z next() {
        // Sum the logarithms after substituting x^k/k! for blocks, x^k/k for cycles.
        Z sum = Z.ZERO;
        for (final Z d : Jaguar.factor(++mN).divisors()) {
          final int k = d.intValueExact();
          final int j = mN / k;
          final Z c = logarithm(k, j);
          if (!c.isZero()) {
            final Z scale = cycles ? d : Functions.FACTORIAL.z(k);
            sum = sum.add(Functions.FACTORIAL.z(mN).divide(scale.pow(j)).divide(Functions.FACTORIAL.z(j)).multiply(c));
          }
        }
        return sum;
      }
    });
  }

  @Override
  public Z next() {
    if (!mFirst) {
      mSeq.skip(mStep - 1);
    }
    mFirst = false;
    return mSeq.next();
  }
}
