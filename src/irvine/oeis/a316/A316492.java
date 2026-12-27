package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A316492 Numbers k such that the average digit in the concatenation of the numbers from 1 through k is an integer.
 * @author Georg Fischer, Gregory Morse
 */
public class A316492 extends FiniteSequence {

  /** Construct the sequence. */
  public A316492() {
    super(1, FINITE, new Z[0]);
    // After 4576 the average is strictly between 4 and 5.
    int sum = 0;
    int digits = 0;
    for (int n = 1; n <= 4576; ++n) {
      sum += Functions.DIGIT_SUM.i(n);
      digits += Functions.DIGIT_LENGTH.i(n);
      if (sum % digits == 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
