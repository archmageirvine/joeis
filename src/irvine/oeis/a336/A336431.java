package irvine.oeis.a336;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336431 Number of ordered ways to write n as the sum of a practical number (A005153) and a generalized heptagonal number (A085787).
 * @author Gregory Morse
 */
public class A336431 extends LambdaSequence {

  /** Construct the sequence. */
  public A336431() {
    super(1, n -> {
      long count = Predicates.PRACTICAL.is(n) ? 1 : 0;
      for (long k = 1; k * (5 * k - 3) / 2 < n; ++k) {
        if (Predicates.PRACTICAL.is(n - k * (5 * k - 3) / 2)) {
          ++count;
        }
        final long q = k * (5 * k + 3) / 2;
        if (q < n && Predicates.PRACTICAL.is(n - q)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
