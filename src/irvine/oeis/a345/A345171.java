package irvine.oeis.a345;

import java.util.Arrays;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A345171 Numbers whose multiset of prime factors has no alternating permutation.
 * @author Gregory Morse
 */
public class A345171 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A345171() {
    super(1, 1, n -> {
      final int[] e = FactorUtils.primeSignature(Z.valueOf(n));
      final int total = Arrays.stream(e).sum();
      // A strict majority must occupy every other position and be an extreme.
      for (int i = 0; i < e.length; ++i) {
        if (2 * e[i] > total + 1 || (2 * e[i] > total && i > 0 && i < e.length - 1)) {
          return true;
        }
      }
      return false;
    });
  }
}
