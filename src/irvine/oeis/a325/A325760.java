package irvine.oeis.a325;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A325760 Heinz number of the frequency span of n.
 * @author Gregory Morse
 */
public class A325760 extends HeinzWords {

  /** Construct the sequence. */
  public A325760() {
    super(A325760::span);
  }

  private static Z span(final int[] p) {
    Z result = Z.ONE;
    final int[] frequencies = new int[p.length];
    int count = 0;
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      result = result.multiply(Functions.PRIME.z(p[k]).pow(j - k));
      frequencies[count++] = j - k;
      k = j;
    }
    if (p.length <= 1) {
      return result;
    }
    Arrays.sort(frequencies, 0, count);
    return result.multiply(span(Arrays.copyOf(frequencies, count)));
  }
}
