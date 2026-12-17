package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A246605 Numbers n such that n = (digital root of n)^(number of digits of n).
 * @author Georg Fischer
 */
public class A246605 extends FiniteSequence {

  /** Construct the sequence. */
  public A246605() {
    super(0, FINITE, new Z[0]);
    for (int digits = 1; Functions.DIGIT_LENGTH.i(Z.NINE.pow(digits)) == digits; ++digits) {
      for (int root = 0; root <= 9; ++root) {
        final Z t = Z.valueOf(root).pow(digits);
        if (Functions.DIGIT_LENGTH.i(t) == digits && Functions.DIGIT_SUM_ROOT.i(t) == root) {
          add(t);
        }
      }
    }
  }
}
