package irvine.oeis.a248;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A248644 Evil numbers (A001969) remaining evil if any digit is deleted (zeros allowed).
 * @author Gregory Morse
 */
public class A248644 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A248644() {
    super(1, 0, n -> {
      if ((Long.bitCount(n) & 1) != 0) {
        return false;
      }
      final String s = Long.toString(n);
      for (int k = 0; k < s.length(); ++k) {
        if ((DigitEdits.number(s.substring(0, k) + s.substring(k + 1)).bitCount() & 1) != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
