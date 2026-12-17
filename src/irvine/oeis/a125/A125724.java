package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A125724 If "sumdigit" denotes the sum of the digits of a number then these are the numbers n such that n=sumdigit(sumdigit(n)^sumdigit(n)).
 * @author Georg Fischer
 */
public class A125724 extends FiniteSequence {

  /** Construct the sequence. */
  public A125724() {
    super(1, FINITE, new Z[0]);
    // For d digits, the result is at most 9 * d * (9d), too small for d >= 5.
    for (int n = 1; n <= 81 * 4 * 4; ++n) {
      final int s = Functions.DIGIT_SUM.i(n);
      if (Functions.DIGIT_SUM.i(Z.valueOf(s).pow(s)) == n) {
        add(Z.valueOf(n));
      }
    }
  }
}
