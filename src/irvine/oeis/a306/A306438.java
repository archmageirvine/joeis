package irvine.oeis.a306;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A306438 Number of non-crossing set partitions whose block sizes are the prime indices of n.
 * @author Gregory Morse
 */
public class A306438 extends HeinzWords {

  /** Construct the sequence. */
  public A306438() {
    super(A306438::count);
  }

  private static Z count(final int[] p) {
    final long weight = Arrays.stream(p).asLongStream().sum();
    Z result = Z.ONE;
    for (int k = 1; k < p.length; ++k) {
      result = result.multiply(weight - k + 1);
    }
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      result = result.divide(Functions.FACTORIAL.z(j - k));
      k = j;
    }
    return result;
  }
}
