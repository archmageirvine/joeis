package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A335072 Numbers with property that if you remove any digit and subtract 1 the result is prime.
 * @author Gregory Morse
 */
public class A335072 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A335072() {
    super(1, 1, n -> {
      if (!Z.valueOf(n / 10 - 1).isPrime()) {
        return false;
      }
      final String s = Long.toString(n);
      for (int k = 0; k < s.length() - 1; ++k) {
        if (!DigitEdits.number(s.substring(0, k) + s.substring(k + 1)).subtract(1).isPrime()) {
          return false;
        }
      }
      return true;
    });
  }
}
