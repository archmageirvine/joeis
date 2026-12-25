package irvine.oeis.a319;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A319191 Coefficient of p(y) / A056239(n)! in Product_{i &gt;= 1} (1 + x_i), where p is power-sum symmetric functions and y is the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A319191 extends HeinzWords {

  /** Construct the sequence. */
  public A319191() {
    super(A319191::coefficient);
  }

  private static Z coefficient(final int[] p) {
    final long sum = Arrays.stream(p).asLongStream().sum();
    Z count = Functions.FACTORIAL.z(sum);
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      count = count.divide(Functions.FACTORIAL.z(j - k).multiply(Z.valueOf(p[k]).pow(j - k)));
      k = j;
    }
    return ((sum - p.length) & 1) == 0 ? count : count.negate();
  }
}
