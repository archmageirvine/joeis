package irvine.oeis.a084;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A084688 Nonnegative integers n such that 2^n uses only distinct decimal digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A084688 extends FiniteSequence {

  protected A084688(final int base) {
    super(1, FINITE, new Z[0]);
    long power = 1;
    for (int k = 0; power < 10000000000L; ++k, power *= base) {
      if (Functions.DISTINCT_DIGIT_COUNT.i(power) == Functions.DIGIT_LENGTH.i(power)) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A084688() {
    this(2);
  }
}
