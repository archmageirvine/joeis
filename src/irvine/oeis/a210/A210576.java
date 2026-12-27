package irvine.oeis.a210;

import java.util.BitSet;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A210576 Positive integers that cannot be expressed as sum of one or more nontrivial binomial coefficients.
 * @author Georg Fischer, Gregory Morse
 */
public class A210576 extends FiniteSequence {

  /** Construct the sequence. */
  public A210576() {
    super(1, FINITE, new Z[0]);
    // Every multiple of 6 can be added, so six consecutive successes suffice.
    final BitSet sums = new BitSet();
    sums.set(0);
    int run = 0;
    for (int n = 1; run < 6; ++n) {
      for (int r = 4; r * (r - 1) / 2 <= n && !sums.get(n); ++r) {
        for (int k = 2; 2 * k <= r; ++k) {
          final int b = Binomial.binomial(r, k).intValueExact();
          if (b <= n && sums.get(n - b)) {
            sums.set(n);
            break;
          }
        }
      }
      if (sums.get(n)) {
        ++run;
      } else {
        add(Z.valueOf(n));
        run = 0;
      }
    }
  }
}
