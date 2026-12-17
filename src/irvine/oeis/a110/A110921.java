package irvine.oeis.a110;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A110921 Numbers n such that n = digit_sum(n)*R(digit_sum(n)) where digit_sum is the sum of digits and R is the digit reversal.
 * @author Georg Fischer
 */
public class A110921 extends FiniteSequence {

  /** Construct the sequence. */
  public A110921() {
    super(1, FINITE, new Z[0]);
    // For d >= 6 digits, 10*(9*d)^2 < 10^(d-1).
    final TreeSet<Z> solutions = new TreeSet<>();
    for (int sum = 1; sum <= 45; ++sum) {
      final Z t = Functions.REVERSE.z(sum).multiply(sum);
      if (Functions.DIGIT_SUM.i(t) == sum) {
        solutions.add(t);
      }
    }
    for (final Z t : solutions) {
      add(t);
    }
  }
}
