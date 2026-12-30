package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A365624 a(n) is the length of the longest word w in the Thue-Morse sequence (A010060) in which every length-n factor of w is unique.
 * @author Gregory Morse
 */
public class A365624 extends Sequence1 {

  private final boolean mPosition;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param position select the first starting position rather than the length
   */
  protected A365624(final boolean position) {
    mPosition = position;
  }

  /** Construct the sequence. */
  public A365624() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    // Equal factors of length >= 4 start at the same parity: a double
    // fixes the alignment, and 0101 and 1010 can start only at even positions.
    // Repeated desubstitution therefore fixes the residue modulo s.
    final int s = Math.max(1, Integer.highestOneBit((mN - 1) / 2));
    // A length-n factor meets at most five s-blocks. Its residue and
    // the underlying letters determine it, including both partial blocks.
    final int[] last = new int[Math.multiplyExact(32, s)];
    // With blocks of size 4s there are at most 4 * 4s factors.
    // A candidate window thus has length < 20s, fitting in two adjacent
    // 32s-blocks. All four pairs occur in the first seven blocks.
    int first = 0;
    int best = 0;
    int start = 0;
    for (int j = 0; j < 7 * 32; ++j) {
      int bits = 0;
      for (int k = 0; k < 5; ++k) {
        bits = 2 * bits + (Integer.bitCount(j + k) & 1);
      }
      for (int r = 0; r < s; ++r) {
        final int i = j * s + r;
        final int size = (r + mN - 1) / s + 1;
        final int key = 32 * r + (bits >>> (5 - size));
        first = Math.max(first, last[key]);
        last[key] = i + 1;
        if (i - first + mN > best) {
          best = i - first + mN;
          start = first;
        }
      }
    }
    return Z.valueOf(mPosition ? start : best);
  }
}
