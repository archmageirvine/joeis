package irvine.oeis.a256;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A256824 Reverse concatenation of distinct digits of all divisors of n in base 10.
 * @author Gregory Morse
 */
public class A256824 extends LambdaSequence {

  /** Construct the sequence. */
  public A256824() {
    super(1, n -> {
      int mask = 0;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        mask |= DigitSetRows.mask(d);
      }
      return DigitSetRows.descendingMask(mask);
    });
  }
}
