package irvine.oeis.a001;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000290;

/**
 * A001422 Numbers which are not the sum of distinct squares. This is the complete list (Sprague).
 * @author Sean A. Irvine
 */
public class A001422 extends FiniteSequence {

  /**
   * Construct the complement of the distinct subset sums.
   * @param parts increasing positive parts, each successor at most twice
   * the preceding part once it reaches 10, with cofinite subset sums
   */
  protected A001422(final Sequence parts) {
    super(1, FINITE, new Z[0]);
    final BitSet sums = new BitSet();
    sums.set(0);
    int part;
    do {
      part = parts.next().intValueExact();
      for (int k = sums.length() - 1; k >= 0; k = sums.previousSetBit(k - 1)) {
        sums.set(k + part);
      }
      // A run of length 2*part overlaps or meets its translate by the
      // next part, giving a run at least twice as long as that next part.
    } while (part < 10 || sums.nextClearBit(part) < 3 * part);
    for (int k = sums.nextClearBit(1); k < part; k = sums.nextClearBit(k + 1)) {
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A001422() {
    this(new A000290().skip());
  }
}
