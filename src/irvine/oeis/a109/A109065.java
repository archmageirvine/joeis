package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A109065 Numerator of the fraction due in month n of the total interest for a one-year installment loan based on the Rule of 78s (each denominator is 78).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109065 extends FiniteSequence {

  /** Construct the sequence. */
  public A109065() {
    super(1, FINITE, new Z[0]);
    for (int k = 12; k > 0; --k) {
      add(Z.valueOf(k));
    }
  }
}
