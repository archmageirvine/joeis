package irvine.oeis.a224;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a060.A060958;

/**
 * A224110 Easter occurrences on March 22, March 23, ..., April 25 during a 5,700,000-year Gregorian Easter cycle.
 * @author Georg Fischer, Gregory Morse
 */
public class A224110 extends FiniteSequence {

  /** Construct the sequence. */
  public A224110() {
    super(1, FINITE, new Z[0]);
    final A060958 easter = new A060958();
    final int[] counts = new int[35];
    for (int k = 0; k < 5700000; ++k) {
      ++counts[easter.next().intValueExact() - 22];
    }
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }
}
