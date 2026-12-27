package irvine.oeis.a248;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A248642 Odious numbers (A000069) remaining odious if any digit is deleted (zeros allowed).
 * @author Gregory Morse
 */
public class A248642 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A248642() {
    super(1, 1, n -> {
      if ((Long.bitCount(n) & 1) != 1) {
        return false;
      }
      final String s = Long.toString(n);
      for (int k = 0; k < s.length(); ++k) {
        if ((DigitEdits.number(s.substring(0, k) + s.substring(k + 1)).bitCount() & 1) != 1) {
          return false;
        }
      }
      return true;
    });
  }
}
