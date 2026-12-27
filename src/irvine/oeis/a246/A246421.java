package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FilterNumberSequence;
import java.util.Arrays;

/**
 * A246421 Numbers n such that (n + digit sum of n) and (n + digit product of n) are nontrivial permutations of the digits of n.
 * @author Gregory Morse
 */
public class A246421 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A246421() {
    super(1, 1, n -> {
      final Z product = Functions.DIGIT_PRODUCT.z(10, n);
      if (product.isZero()) {
        return false;
      }
      final int[] digits = ZUtils.digitCounts(n);
      final Z value = Z.valueOf(n);
      return Arrays.equals(digits, ZUtils.digitCounts(value.add(product)))
        && Arrays.equals(digits, ZUtils.digitCounts(value.add(Functions.DIGIT_SUM.z(10, n))));
    });
  }
}
