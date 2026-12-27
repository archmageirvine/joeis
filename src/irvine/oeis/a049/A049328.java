package irvine.oeis.a049;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A049328 Numbers whose prime factors (taken with multiplicity) sum to 20.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A049328 extends FiniteSequence {

  /** Construct the sequence. */
  public A049328() {
    super(1, FINITE, new Z[0]);
    // For a fixed sum the product is greatest with as many threes as possible.
    final long limit = 2 * LongUtils.pow(3, 6);
    for (int k = 1; k <= limit; ++k) {
      if (Functions.SOPFR.i(k) == 20) {
        add(Z.valueOf(k));
      }
    }
  }
}
