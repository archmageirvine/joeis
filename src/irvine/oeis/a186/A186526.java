package irvine.oeis.a186;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.PermutationCycleCounter;
import irvine.oeis.Sequence0;

/**
 * A186526 Number T(n,k) of permutations on n elements with exactly k 3-cycles; triangle read by rows.
 * @author Gregory Morse
 */
public class A186526 extends Sequence0 {

  /** Construct the sequence. */
  public A186526() {
    super();
  }

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN / 3) {
      ++mN;
      mK = 0;
    }
    final int labels = 3 * mK;
    return Binomial.binomial(mN, labels).multiply(PermutationCycleCounter.monoCycleCount(labels, 3))
      .multiply(PermutationCycleCounter.withoutLength(mN - labels, 3));
  }
}
