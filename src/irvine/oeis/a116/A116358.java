package irvine.oeis.a116;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A116358 Numbers that cannot be written as sum of products of two successive primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A116358 extends FiniteSequence {

  /** Construct the sequence. */
  public A116358() {
    super(1, FINITE, new Z[0]);
    // Six consecutive sums suffice since 2*3 can then be added repeatedly.
    final BitSet sums = new BitSet();
    sums.set(0);
    int run = 0;
    for (int n = 1; run < 6; ++n) {
      for (int p = 2; ; ) {
        final int q = Functions.NEXT_PRIME.i(p);
        if (p * q > n) {
          break;
        }
        if (sums.get(n - p * q)) {
          sums.set(n);
          break;
        }
        p = q;
      }
      if (sums.get(n)) {
        ++run;
      } else {
        run = 0;
        add(Z.valueOf(n));
      }
    }
  }
}
