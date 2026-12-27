package irvine.oeis;

/**
 * Refinements and coarsenings of the staircase partition in Heinz order.
 * @author Gregory Morse
 */
public class HeinzStaircaseSequence extends HeinzPartitionSequence {

  /**
   * Construct the sequence.
   * @param refine split the parts to form a staircase rather than combine them
   */
  protected HeinzStaircaseSequence(final boolean refine) {
    super(false, p -> matches(p, refine));
  }

  private static boolean matches(final int[] parts, final boolean refine) {
    long remaining = sum(parts);
    int k = 0;
    while (remaining > 0) {
      remaining -= ++k;
    }
    if (remaining != 0 || (refine ? k < parts.length : k > parts.length)) {
      return false;
    }
    final int[] stairs = new int[k];
    for (int j = 0; j < k; ++j) {
      stairs[j] = k - j;
    }
    return refine ? pack(stairs, 0, parts) : pack(parts, 0, stairs);
  }

  private static boolean pack(final int[] parts, final int pos, final int[] bins) {
    if (pos == parts.length) {
      return true;
    }
    for (int k = 0; k < bins.length; ++k) {
      if (bins[k] >= parts[pos] && (k == 0 || bins[k] != bins[k - 1])) {
        bins[k] -= parts[pos];
        if (pack(parts, pos + 1, bins)) {
          return true;
        }
        bins[k] += parts[pos];
      }
    }
    return false;
  }
}
