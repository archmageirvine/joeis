package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A204691 Numbers n such that n contains exactly 5 digits, all distinct, and n^2 contains exactly 9 distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A204691 extends FiniteSequence {

  /** Construct the sequence. */
  public A204691() {
    super(1, FINITE, new Z[0]);
    for (long n = 10000; n * n < 1000000000; ++n) {
      if (Functions.DISTINCT_DIGIT_COUNT.i(n) == 5 && Functions.DISTINCT_DIGIT_COUNT.i(n * n) == 9) {
        add(Z.valueOf(n));
      }
    }
  }
}
