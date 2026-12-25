package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230093 Number of values of k such that k + (sum of digits of k) is n.
 * @author Gregory Morse
 */
public class A230093 extends LambdaSequence {

  /** Construct the sequence. */
  public A230093() {
    super(0, A230093::count);
  }

  private static Z count(final long n) {
    long count = 0;
    for (long k = Math.max(0, n - 9L * Functions.DIGIT_LENGTH.i(n)); k <= n; ++k) {
      if (Functions.DIGIT_SUM.i(k) == n - k) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
