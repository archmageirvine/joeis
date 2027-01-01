package irvine.oeis.a349;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A349794 Numbers whose prime signature has an odd term other than the first or last.
 * @author Gregory Morse
 */
public class A349794 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A349794() {
    super(1, 1, n -> {
      final int[] e = FactorUtils.primeSignature(Z.valueOf(n));
      for (int i = 1; i < e.length - 1; ++i) {
        if ((e[i] & 1) != 0) {
          return true;
        }
      }
      return false;
    });
  }
}
