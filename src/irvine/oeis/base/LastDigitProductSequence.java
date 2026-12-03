package irvine.oeis.base;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * Products of two integers greater than one with a specified common last digit.
 * @author Gregory Morse
 */
public class LastDigitProductSequence extends FilterSequence {

  /**
   * Construct the sequence.
   * @param start first candidate
   * @param step step between candidates
   * @param all require a factorization for every supplied digit
   * @param digits allowed last digits
   */
  public LastDigitProductSequence(final int start, final int step, final boolean all, final int... digits) {
    super(1, new LambdaSequence(0, n -> Z.valueOf(n).multiply(step).add(start)), n -> matches(n, all, digits));
  }

  static boolean matches(final Z n, final boolean all, final int... digits) {
    final long last = n.mod(10);
    int needed = 0;
    for (final int digit : digits) {
      if (digit * digit % 10 == last) {
        needed |= 1 << digit;
      } else if (all) {
        return false;
      }
    }
    if (needed != 0) {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (!Z.ONE.equals(d) && !n.equals(d)) {
          final int bit = 1 << (int) d.mod(10);
          if ((needed & bit) != 0 && n.divide(d).mod(10) == d.mod(10)) {
            needed ^= bit;
            if (!all || needed == 0) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }
}
