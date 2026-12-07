package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts occurrences of the binary expansion of n as a step pattern.
 * @author Gregory Morse
 */
public class BinaryStepPatternOccurrences extends AbstractSequence {
  private final int mOccurrences;
  private final boolean mDyck;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first size
   * @param occurrences prescribed number of occurrences, or -1 for the total
   * @param dyck true for Dyck paths; false for up/down steps of permutations
   */
  protected BinaryStepPatternOccurrences(final int offset, final int occurrences, final boolean dyck) {
    super(offset);
    mN = offset - 1;
    mOccurrences = occurrences;
    mDyck = dyck;
  }

  private Z dyck(final String pattern) {
    final int states = pattern.length();
    final int[][] transition = new int[states][2];
    final int[][] marks = new int[states][2];
    for (int s = 0; s < states; ++s) {
      for (int d = 0; d < 2; ++d) {
        final String word = pattern.substring(0, s) + (char) ('0' + d);
        marks[s][d] = word.equals(pattern) ? 1 : 0;
        int k = Math.min(states - 1, word.length());
        while (!word.endsWith(pattern.substring(0, k))) {
          --k;
        }
        transition[s][d] = k;
      }
    }
    Z[][][] layer = new Z[mN + 1][states][mOccurrences + 1];
    layer[0][0][0] = Z.ONE;
    for (int step = 0; step < 2 * mN; ++step) {
      final Z[][][] next = new Z[mN + 1][states][mOccurrences + 1];
      for (int h = step & 1; h <= Math.min(step, 2 * mN - step); h += 2) {
        for (int s = 0; s < states; ++s) {
          for (int k = 0; k <= mOccurrences; ++k) {
            final Z count = layer[h][s][k];
            if (count != null) {
              for (int d = 0; d < 2; ++d) {
                final int height = h + 2 * d - 1;
                final int target = transition[s][d];
                final int hits = k + marks[s][d];
                if (height >= 0 && height < 2 * mN - step && hits <= mOccurrences) {
                  final Z prev = next[height][target][hits];
                  next[height][target][hits] = prev == null ? count : prev.add(count);
                }
              }
            }
          }
        }
      }
      layer = next;
    }
    Z total = Z.ZERO;
    for (final Z[] state : layer[0]) {
      if (state[mOccurrences] != null) {
        total = total.add(state[mOccurrences]);
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final String binary = Integer.toBinaryString(++mN);
    if (mDyck) {
      return dyck(binary);
    }
    final String steps = binary.replace('0', 'D').replace('1', 'U');
    if (mOccurrences >= 0) {
      return new ConsecutiveStepPatternSequence(mN, mOccurrences, steps).next();
    }
    final int window = steps.length() + 1;
    if (window > mN) {
      return Z.ZERO;
    }
    // The rank pattern of any fixed window is uniformly distributed.
    return new ConsecutiveStepPatternSequence(window, 1, steps).next()
      .multiply(Functions.FACTORIAL.z(mN).divide(Functions.FACTORIAL.z(window)))
      .multiply(mN - window + 1);
  }
}
