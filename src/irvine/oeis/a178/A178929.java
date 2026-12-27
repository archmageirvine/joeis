package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A178929 Numbers m such that m*reversal(m) contains every decimal digit exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A178929 extends FiniteSequence {

  /** Construct the sequence. */
  public A178929() {
    super(1, FINITE, new Z[0]);
    // At most one trailing zero is possible, so seven digits would
    // already give a product of more than ten digits.
    for (long m = 1; m < 1000000; ++m) {
      if (m % 100 != 0) {
        final long n = m * Functions.REVERSE.l(m);
        if (n < 10000000000L && Functions.SYNDROME.i(n) == 1023) {
          add(Z.valueOf(m));
        }
      }
    }
  }
}
