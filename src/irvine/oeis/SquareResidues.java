package irvine.oeis;

import java.util.BitSet;

/**
 * Squares or nonsquares modulo a fixed positive integer.
 * @author Gregory Morse
 */
public class SquareResidues extends FiniteSequence {

  private static int[] residues(final int modulus, final boolean squares) {
    final BitSet set = new BitSet(modulus);
    // Opposite residues have the same square.
    for (long k = 0; k <= modulus / 2; ++k) {
      set.set((int) (k * k % modulus));
    }
    if (!squares) {
      set.flip(0, modulus);
    }
    return set.stream().toArray();
  }

  /**
   * Construct the sequence in increasing order.
   * @param modulus positive modulus
   * @param squares true for squares, false for nonsquares
   */
  public SquareResidues(final int modulus, final boolean squares) {
    super(1, FINITE, residues(modulus, squares));
  }
}
