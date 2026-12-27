package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A054659 Increasing sequence with no repeating digits and no digits shared with previous term.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A054659 extends FiniteSequence {

  /** Construct the sequence. */
  public A054659() {
    super(1, FINITE, new Z[0]);
    // No two successive terms can both have more than five digits.
    int used = 0;
    for (int n = 0; n < 100000; ++n) {
      final int mask = Functions.SYNDROME.i(n);
      if ((used & mask) == 0 && Integer.bitCount(mask) == Functions.DIGIT_LENGTH.i(n)) {
        add(Z.valueOf(n));
        used = mask;
      }
    }
  }
}
