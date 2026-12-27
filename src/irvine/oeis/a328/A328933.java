package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A328933 For any negative number, add the digits (assigning the negative sign just to the first digit), square the result and add it to the original number. This sequence shows negative numbers which give a positive answer.
 * @author Georg Fischer, Gregory Morse
 */
public class A328933 extends FiniteSequence {

  /** Construct the sequence. */
  public A328933() {
    super(1, FINITE, new Z[0]);
    // From five digits onwards, (9d)^2 < 10^(d-1).
    for (int k = 1; k < 10000; ++k) {
      final int t = Functions.DIGIT_SUM.i(k) - 2 * (String.valueOf(k).charAt(0) - '0');
      if (t * t > k) {
        add(Z.valueOf(-k));
      }
    }
  }
}
