package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A345297 a(n) is the least k &gt;= 0 such that A331835(k) = n.
 * @author Gregory Morse
 */
public class A345297 extends LambdaSequence {

  /** Construct the sequence. */
  public A345297() {
    super(0, n -> {
      long total = 0;
      int k = 0;
      while (total < n) {
        total += k == 0 ? 1 : Functions.PRIME.l(k);
        ++k;
      }
      // Each weight is at most one more than the sum of all earlier weights.
      long remaining = n;
      Z result = Z.ZERO;
      while (--k >= 0) {
        final long w = k == 0 ? 1 : Functions.PRIME.l(k);
        total -= w;
        if (remaining > total) {
          result = result.setBit(k);
          remaining -= w;
        }
      }
      return result;
    });
  }
}
