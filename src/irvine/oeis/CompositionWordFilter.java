package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;
import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Ranks selected by word properties of standard compositions.
 * @author Gregory Morse
 */
public class CompositionWordFilter extends CompositionRankFilter {

  /**
   * Select ranks by the designated word property.
   * @param offset sequence offset
   * @param predicate test on the composition
   */
  protected CompositionWordFilter(final int offset, final Predicate<int[]> predicate) {
    super(offset, predicate);
  }

  /**
   * Test extremality among cyclic rotations.
   * @param parts composition parts
   * @param reverse read the composition in reverse order
   * @param greatest require lexicographic maximum instead of minimum
   * @param strict forbid ties with a nontrivial rotation
   * @return whether the composition has the specified extremality
   */
  protected static boolean cyclicExtreme(final int[] parts, final boolean reverse,
                                         final boolean greatest, final boolean strict) {
    for (int shift = 1; shift < parts.length; ++shift) {
      int comparison = 0;
      for (int k = 0; k < parts.length && comparison == 0; ++k) {
        final int j = k >= parts.length - shift ? k - (parts.length - shift) : k + shift;
        if (reverse) {
          comparison = Integer.compare(parts[parts.length - 1 - k], parts[parts.length - 1 - j]);
        } else {
          comparison = Integer.compare(parts[k], parts[j]);
        }
      }
      if (strict && comparison == 0 || (greatest ? comparison < 0 : comparison > 0)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test for distinct parts with each pair sharing a divisor larger than one.
   * @param parts composition parts
   * @return whether the pair condition holds
   */
  protected static boolean strictPairwiseNoncoprime(final int[] parts) {
    for (int i = 0; i < parts.length; ++i) {
      for (int j = 0; j < i; ++j) {
        if (parts[i] == parts[j] || Functions.GCD.i(parts[i], parts[j]) == 1) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Compute a signed sum with a repeating four-sign pattern.
   * @param parts composition parts
   * @param positives bit mask of positive positions within a block of four
   * @param reverse iterate over the parts in reverse order
   * @return the signed sum
   */
  protected static int signedSum(final int[] parts, final int positives, final boolean reverse) {
    int total = 0;
    for (int k = 0; k < parts.length; ++k) {
      final int part = parts[reverse ? parts.length - 1 - k : k];
      total += ((positives >>> (k & 3)) & 1) == 1 ? part : -part;
    }
    return total;
  }

  /**
   * Test whether the parts can be split into two submultisets with equal sums.
   * @param parts composition parts
   * @return whether an equal split exists
   */
  protected static boolean equalSplit(final int[] parts) {
    final int sum = Arrays.stream(parts).sum();
    if ((sum & 1) != 0) {
      return false;
    }
    Z possible = Z.ONE;
    for (final int part : parts) {
      possible = possible.or(possible.shiftLeft(part));
    }
    return possible.testBit(sum / 2);
  }

  /**
   * Test for the dashed pattern 1-32 or its reverse 23-1.
   * @param parts composition parts
   * @param reverse read the parts in reverse order
   * @return whether the pattern occurs
   */
  protected static boolean dashedPattern(final int[] parts, final boolean reverse) {
    int earlier = Integer.MAX_VALUE;
    for (int i = 0; i + 2 < parts.length; ++i) {
      final int k = reverse ? parts.length - 1 - i : i;
      final int step = reverse ? -1 : 1;
      earlier = Math.min(earlier, parts[k]);
      if (earlier < parts[k + 2 * step] && parts[k + 2 * step] < parts[k + step]) {
        return true;
      }
    }
    return false;
  }

  /**
   * Test whether all consecutive pair sums are distinct.
   * @param parts composition parts
   * @return whether the first sums are distinct
   */
  protected static boolean distinctFirstSums(final int[] parts) {
    final BitSet seen = new BitSet();
    for (int k = 1; k < parts.length; ++k) {
      final int sum = parts[k - 1] + parts[k];
      if (seen.get(sum)) {
        return false;
      }
      seen.set(sum);
    }
    return true;
  }

  /**
   * Test whether the parts read the same in both orders.
   * @param parts composition parts
   * @return whether the composition is a palindrome
   */
  protected static boolean palindrome(final int[] parts) {
    for (int i = 0, j = parts.length - 1; i < j; ++i, --j) {
      if (parts[i] != parts[j]) {
        return false;
      }
    }
    return true;
  }
}
