package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378119 a(n) is the smallest positive k such that the digit sums of k and k + 1 are both divisible by n, or -1 if no such pair exists.
 * @author Gregory Morse
 */
public class A378119 extends LambdaSequence {

  /** Construct the sequence. */
  public A378119() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      if (n % 3 == 0) {
        return Z.NEG_ONE;
      }
      // Incrementing the number changes its digit sum by 1 - 9*t.
      int k = 1;
      while ((1 + k * (n % 9)) % 9 != 0) {
        ++k;
      }
      final int suffix = Math.toIntExact((1 + k * n) / 9);
      final int length = Math.toIntExact((n + 8) / 9);
      long remaining = n - 1;
      final StringBuilder s = new StringBuilder(length + suffix);
      // The prefix ends in a digit at most 8 and has digit sum n - 1.
      for (int i = length - 1; i > 0; --i) {
        final long d = Math.max(i == length - 1 ? 1 : 0, remaining - 9L * i + 1);
        s.append(d);
        remaining -= d;
      }
      s.append(remaining).append("9".repeat(suffix));
      return new Z(s);
    });
  }
}
