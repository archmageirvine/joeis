package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A125526 Numbers k for which the sum of the digits of k raised to the sum of the digits of k itself is equal to k. If "sumdigit" denotes the sum of the digits of a number then these are the numbers k such that k = sumdigit(k^sumdigit(k)).
 * @author Georg Fischer
 */
public class A125526 extends FiniteSequence {

  /** Construct the sequence. */
  public A125526() {
    super(1, FINITE, new Z[0]);
    // For d digits, the result is at most 9 * d * (9d), too small for d >= 5.
    for (int n = 1; n <= 81 * 4 * 4; ++n) {
      final int s = Functions.DIGIT_SUM.i(n);
      if (Functions.DIGIT_SUM.i(Z.valueOf(n).pow(s)) == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
