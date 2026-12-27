package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A102282 Smallest possible example of an MSTD ("More sums than differences") set.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A102282 extends FiniteSequence {

  private static boolean dominant(final int set) {
    int sums = 0;
    int differences = 0;
    for (int m = set; m != 0; m &= m - 1) {
      final int k = Integer.numberOfTrailingZeros(m);
      sums |= set << k;
      differences |= set << (15 - k);
    }
    return Integer.bitCount(sums) > Integer.bitCount(differences);
  }

  /**
   * Construct the sequence.
   * @param reflect reflect the first example about its midpoint
   */
  protected A102282(final boolean reflect) {
    super(1, FINITE, new Z[0]);
    // Translate the least element to 0; the first example fits in 16 bits.
    for (int mask = 1; mask < 1 << 16; mask += 2) {
      if (dominant(mask)) {
        final int last = 31 - Integer.numberOfLeadingZeros(mask);
        for (int k = 0; k <= last; ++k) {
          if ((mask & (1 << (reflect ? last - k : k))) != 0) {
            add(Z.valueOf(k));
          }
        }
        return;
      }
    }
  }

  /** Construct the sequence. */
  public A102282() {
    this(false);
  }
}
