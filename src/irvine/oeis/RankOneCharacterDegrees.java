package irvine.oeis;

import irvine.math.z.Z;

/**
 * Complex irreducible character degrees of SL(2,q) for odd q and of Sz(q).
 * @author Gregory Morse
 */
public class RankOneCharacterDegrees extends FiniteSequence {

  private void repeat(final long degree, final int multiplicity) {
    for (int k = 0; k < multiplicity; ++k) {
      add(Z.valueOf(degree));
    }
  }

  /**
   * Construct the degree sequence in increasing order with multiplicities.
   * @param q field size
   * @param suzuki true for Sz(q), false for SL(2,q)
   */
  protected RankOneCharacterDegrees(final int q, final boolean suzuki) {
    super(1, FINITE, new Z[0]);
    add(Z.ONE);
    if (suzuki) {
      final int r = 1 << ((Integer.numberOfTrailingZeros(q) + 1) / 2);
      repeat((q - 1L) * (r / 2), 2);
      repeat((q - 1L) * (q - r + 1), (q + r) / 4);
      add(Z.valueOf((long) q * q));
      repeat((long) q * q + 1, (q - 2) / 2);
      repeat((q - 1L) * (q + r + 1), (q - r) / 4);
    } else {
      repeat((q - 1) / 2, 2);
      repeat((q + 1) / 2, 2);
      repeat(q - 1, (q - 1) / 2);
      add(Z.valueOf(q));
      repeat(q + 1, (q - 3) / 2);
    }
  }
}
