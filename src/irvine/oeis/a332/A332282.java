package irvine.oeis.a332;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A332282 Numbers whose unsorted prime signature is not unimodal.
 * @author Gregory Morse
 */
public class A332282 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A332282() {
    super(1, 1, n -> {
      final int[] e = FactorUtils.primeSignature(Z.valueOf(n));
      boolean falling = false;
      for (int i = 1; i < e.length; ++i) {
        if (e[i] < e[i - 1]) {
          falling = true;
        } else if (falling && e[i] > e[i - 1]) {
          return true;
        }
      }
      return false;
    });
  }
}
