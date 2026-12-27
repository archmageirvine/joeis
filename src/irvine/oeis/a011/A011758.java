package irvine.oeis.a011;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A011758 Barker sequence of length 13.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A011758 extends FiniteSequence {

  private static boolean isBarker(final int word) {
    for (int lag = 1; lag < 13; ++lag) {
      final int differences = Integer.bitCount(((word << lag) ^ word) & ((1 << 13) - (1 << lag)));
      if (Math.abs(13 - lag - 2 * differences) > 1) {
        return false;
      }
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param binary use 0,1 in place of +1,-1
   */
  protected A011758(final boolean binary) {
    super(1, FINITE, new Z[0]);
    // Take the lexicographically first binary Barker word of length 13.
    for (int word = 0; word < 1 << 13; ++word) {
      if (isBarker(word)) {
        for (int j = 12; j >= 0; --j) {
          final int bit = (word >>> j) & 1;
          add(Z.valueOf(binary ? bit : 1 - 2 * bit));
        }
        return;
      }
    }
  }

  /** Construct the sequence. */
  public A011758() {
    this(false);
  }
}
