package irvine.oeis.base;

import java.util.function.BiPredicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.Roman;

/**
 * Filter the standard Roman numerals from 1 to 3999.
 * @author Gregory Morse
 */
public abstract class RomanNumeralSequence extends FiniteSequence {

  protected RomanNumeralSequence(final BiPredicate<Integer, String> test) {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k < 4000; ++k) {
      if (test.test(k, Roman.roman(k))) {
        add(Z.valueOf(k));
      }
    }
  }
}
