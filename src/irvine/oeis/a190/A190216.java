package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A190216 Let s(k) be the sum of the decimal digits of a number k. a(n) is the smallest k such that s(k)*(s(k)+n)=k, or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A190216 extends LambdaSequence {

  /** Construct the sequence. */
  public A190216() {
    super(1, n -> {
      // For d-digit n, s >= 90d gives s*(s+n) < 10^(s/9).
      final int limit = 90 * Long.toString(n).length();
      for (int s = 1; s < limit; ++s) {
        final Z k = Z.valueOf(n).add(s).multiply(s);
        if (Functions.DIGIT_SUM.l(k) == s) {
          return k;
        }
      }
      return Z.ZERO;
    });
  }
}
