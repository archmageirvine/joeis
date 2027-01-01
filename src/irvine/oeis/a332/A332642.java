package irvine.oeis.a332;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A332642 Numbers whose negated unsorted prime signature is not unimodal.
 * @author Gregory Morse
 */
public class A332642 extends FilterNumberSequence {

  private static boolean turns(final int[] e, final int direction) {
    boolean rising = false;
    for (int i = 1; i < e.length; ++i) {
      final int change = direction * (e[i] - e[i - 1]);
      if (change < 0 && rising) {
        return true;
      }
      rising |= change > 0;
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param both require both a peak and a valley
   */
  protected A332642(final boolean both) {
    super(1, 1, n -> {
      final int[] e = FactorUtils.primeSignature(Z.valueOf(n));
      return turns(e, 1) && (!both || turns(e, -1));
    });
  }

  /** Construct the sequence. */
  public A332642() {
    this(false);
  }
}
