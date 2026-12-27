package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A384919 Tooth numbering system (permanent), FDI and ISO 3950.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A384919 extends FiniteSequence {

  A384919(final int first, final int teeth) {
    super(1, FINITE, new Z[0]);
    for (final int quadrant : new int[] {first, first + 1, first + 3, first + 2}) {
      for (int k = 1; k <= teeth; ++k) {
        add(Z.valueOf(10 * quadrant + (quadrant == first || quadrant == first + 3 ? teeth + 1 - k : k)));
      }
    }
  }

  /** Construct the sequence. */
  public A384919() {
    this(1, 8);
  }
}
