package irvine.oeis.a069;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A069172 Smallest triangular number such that arithmetic mean of its digits = n (sum of the digits = n times the number of digits).
 * @author Georg Fischer
 */
public class A069172 extends FiniteSequence {

  /** Construct the sequence. */
  public A069172() {
    super(1, FINITE, new Z[0]);
    // Mean 9 would require all nines, hence a triangular number congruent to 9 modulo 10.
    for (int n = 1; n <= 8; ++n) {
      long t = 0;
      long limit = 10;
      int target = n;
      for (long k = 1; ; ++k) {
        t += k;
        if (t >= limit) {
          limit *= 10;
          target += n;
        }
        if (Functions.DIGIT_SUM.i(t) == target) {
          add(Z.valueOf(t));
          break;
        }
      }
    }
  }
}
