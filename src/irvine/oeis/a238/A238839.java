package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a272.A272696;

/**
 * A238839 List of Coxeter numbers of the 24 even unimodular lattices in dimension 24.
 * @author Georg Fischer, Gregory Morse
 */
public class A238839 extends FiniteSequence {

  private static void include(final int[] counts, final int rank) {
    for (int j = rank; j < counts.length; ++j) {
      counts[j] += counts[j - rank];
    }
  }

  /**
   * Enumerate rank-24 ADE decompositions with common Coxeter number.
   * @param dType require a D component and exclude A components
   */
  protected A238839(final boolean dType) {
    super(1, FINITE, new Z[0]);
    if (!dType) {
      add(Z.ZERO); // Leech lattice
    }
    final A272696 exceptional = new A272696();
    for (int h = 2; h <= 2 * (24 - 1); ++h) {
      final int[] counts = new int[25];
      counts[0] = 1;
      if (!dType) {
        include(counts, h - 1);
      }
      for (int r = 6; r <= 8; ++r) {
        if (exceptional.a(r).intValue() == h) {
          include(counts, r);
        }
      }
      final int withoutD = dType ? counts[24] : 0;
      if (h >= 6 && (h & 1) == 0) {
        include(counts, h / 2 + 1);
      }
      for (int k = withoutD; k < counts[24]; ++k) {
        add(Z.valueOf(h));
      }
    }
  }

  /** Construct the sequence. */
  public A238839() {
    this(false);
  }
}
