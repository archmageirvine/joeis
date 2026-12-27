package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A123120 Numbers k&gt;0 such that m+k is not the sum of m nonzero squares for any m&gt;5.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A123120 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param shift amount added to the missing sums
   */
  protected A123120(final int shift) {
    super(1, FINITE, new Z[0]);
    // Subtract 1 from each square. The generators 3 and 8 already
    // represent everything from (3-1)(8-1) on; the next generator is 15.
    for (int k = 1; k < (3 - 1) * (8 - 1); ++k) {
      if (k % 3 != 0 && (k < 8 || (k - 8) % 3 != 0)) {
        add(Z.valueOf(k + shift));
      }
    }
  }

  /** Construct the sequence. */
  public A123120() {
    this(0);
  }
}
