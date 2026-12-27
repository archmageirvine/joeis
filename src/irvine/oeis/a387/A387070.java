package irvine.oeis.a387;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;
import irvine.oeis.base.DigitSetRows;

/**
 * A387070 Remove every digit that appears in n from the decimal representation of n^2. If no digits remain, set a(n) = 0.
 * @author Gregory Morse
 */
public class A387070 extends LambdaSequence {

  /** Construct the sequence. */
  public A387070() {
    super(0, n -> {
      final int mask = DigitSetRows.mask(Z.valueOf(n));
      final String square = Z.valueOf(n).square().toString();
      final StringBuilder result = new StringBuilder();
      for (int k = 0; k < square.length(); ++k) {
        final char d = square.charAt(k);
        if ((mask & (1 << (d - '0'))) == 0) {
          result.append(d);
        }
      }
      return DigitEdits.number(result);
    });
  }
}
