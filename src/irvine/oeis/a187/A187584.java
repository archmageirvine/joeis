package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A187584 Least number divisible by at least n of its digits, different and &gt; 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A187584 extends FiniteSequence {

  /** Construct the sequence. */
  public A187584() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 8; ++n) {
      long best = Long.MAX_VALUE;
      for (int mask = 4; mask < 1024; mask += 4) {
        if (Integer.bitCount(mask) == n) {
          long step = 1;
          for (int d = 2; d <= 9; ++d) {
            if ((mask & (1 << d)) != 0) {
              step = Functions.LCM.l(step, d);
            }
          }
          for (long k = step; k < best; k += step) {
            if ((Functions.SYNDROME.i(k) & mask) == mask) {
              best = k;
              break;
            }
          }
        }
      }
      add(Z.valueOf(best));
    }
  }
}
