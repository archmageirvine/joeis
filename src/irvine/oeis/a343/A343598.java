package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A343598 Positive integers k such that exactly half the integers in [1..k] are divisible by a 7-smooth composite number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A343598 extends FiniteSequence {

  /** Construct the sequence. */
  public A343598() {
    super(1, FINITE, new int[0]);
    final int product = 2 * 3 * 5 * 7;
    final int period = product * product;
    final int[] balance = new int[period + 1];
    int min = 0;
    for (int k = 1; k <= period; ++k) {
      // The gcd with the squared primorial is composite precisely on a hit.
      final int g = Functions.GCD.i(k, period);
      final boolean hit = g > 1 && g != 2 && g != 3 && g != 5 && g != 7;
      balance[k] = balance[k - 1] + (hit ? 1 : -1);
      min = Math.min(min, balance[k]);
    }
    for (int shift = 0; shift + min <= 0; shift += balance[period]) {
      final int start = shift / balance[period] * period;
      for (int k = 1; k <= period; ++k) {
        if (shift + balance[k] == 0) {
          add(Z.valueOf(start + k));
        }
      }
    }
  }
}
