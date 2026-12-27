package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a129.A129766;

/**
 * A117133 Dimensions of the traditional Cartan exceptional group sequence A1, G2, F4, E6, E7, E8.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A117133 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param includeA1 include the initial A1
   * @param ratio divide by rank
   */
  protected A117133(final boolean includeA1, final boolean ratio) {
    super(1, FINITE, new Z[0]);
    final A129766 exponents = new A129766();
    for (final int rank : new int[] {1, 2, 4, 6, 7, 8}) {
      Z dimension = Z.valueOf(rank);
      for (int k = 0; k < rank; ++k) {
        dimension = dimension.add(exponents.next().multiply2());
      }
      if (includeA1 || rank > 1) {
        add(ratio ? dimension.divide(rank) : dimension);
      }
    }
  }

  /** Construct the sequence. */
  public A117133() {
    this(true, false);
  }
}
