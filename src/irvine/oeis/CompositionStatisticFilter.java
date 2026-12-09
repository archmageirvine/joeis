package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;
import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Ranks selected by order and arithmetic statistics of positive compositions.
 * @author Gregory Morse
 */
public class CompositionStatisticFilter extends CompositionRankFilter {

  /**
   * Select ranks by a property of the corresponding compositions.
   * @param offset sequence offset
   * @param predicate test on the parts of a composition
   */
  protected CompositionStatisticFilter(final int offset, final Predicate<int[]> predicate) {
    super(offset, predicate);
  }

  private static BitSet distinct(final int[] parts) {
    final BitSet values = new BitSet();
    for (final int value : parts) {
      values.set(value);
    }
    return values;
  }

  /**
   * Test whether the distinct parts form an interval.
   * @param parts composition parts
   * @param initial require the interval to start at 1
   * @return whether the parts are gapless
   */
  protected static boolean coversInterval(final int[] parts, final boolean initial) {
    if (parts.length == 0) {
      return true;
    }
    final BitSet values = distinct(parts);
    return values.length() - (initial ? 1 : values.nextSetBit(1)) == values.cardinality();
  }

  /**
   * Test whether the composition permutes 1 through its length.
   * @param parts composition parts
   * @return whether all elements of the initial interval occur once
   */
  protected static boolean isPermutation(final int[] parts) {
    final BitSet values = distinct(parts);
    return values.length() <= parts.length + 1L && values.cardinality() == parts.length;
  }

  /**
   * Test all pairs separated by at least the given number of positions.
   * @param parts composition parts
   * @param separation minimum distance between indices
   * @param increasing true for weakly increasing order
   * @return whether the comparisons all have the selected direction
   */
  protected static boolean ordered(final int[] parts, final int separation, final boolean increasing) {
    int bound = increasing ? 0 : Integer.MAX_VALUE;
    for (int k = separation; k < parts.length; ++k) {
      bound = increasing ? Math.max(bound, parts[k - separation]) : Math.min(bound, parts[k - separation]);
      if (increasing ? parts[k] < bound : parts[k] > bound) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test for at most one change of direction, in the indicated order.
   * @param parts composition parts
   * @param peak true for weak increase followed by weak decrease
   * @return whether the composition is unimodal in the indicated direction
   */
  protected static boolean unimodal(final int[] parts, final boolean peak) {
    boolean turned = false;
    final int first = peak ? 1 : -1;
    for (int k = 1; k < parts.length; ++k) {
      final int direction = Integer.compare(parts[k], parts[k - 1]);
      if (direction == -first) {
        turned = true;
      } else if (direction == first && turned) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test for alternating comparisons with a specified first direction.
   * @param parts composition parts
   * @param up true to start with an increase
   * @param strict whether an equality fails either comparison
   * @return whether every comparison has the required direction
   */
  protected static boolean alternating(final int[] parts, final boolean up, final boolean strict) {
    int direction = up ? 1 : -1;
    for (int k = 1; k < parts.length; ++k) {
      final int comparison = direction * Integer.compare(parts[k], parts[k - 1]);
      if (comparison < 0 || strict && comparison == 0) {
        return false;
      }
      direction = -direction;
    }
    return true;
  }

  /**
   * Test for alternation starting in either direction.
   * @param parts composition parts
   * @param strict whether comparisons must be strict
   * @return whether either starting direction works
   */
  protected static boolean isAlternating(final int[] parts, final boolean strict) {
    return alternating(parts, true, strict) || alternating(parts, false, strict);
  }

  /**
   * Test for a concatenation of equal pairs.
   * @param parts composition parts
   * @param distinct whether pair values must all differ
   * @param runs whether consecutive pairs must have different values
   * @return whether the parts form the required pairs
   */
  protected static boolean twins(final int[] parts, final boolean distinct, final boolean runs) {
    if ((parts.length & 1) != 0) {
      return false;
    }
    final BitSet seen = new BitSet();
    for (int k = 0; k < parts.length; k += 2) {
      final int value = parts[k];
      if (parts[k + 1] != value || distinct && seen.get(value) || runs && k > 0 && parts[k - 1] == value) {
        return false;
      }
      if (distinct) {
        seen.set(value);
      }
    }
    return true;
  }

  /**
   * Test the nonempty composition for pairwise coprimality.
   * @param parts composition parts
   * @param singleton true if every singleton is accepted
   * @return whether the coprimality condition holds
   */
  protected static boolean pairwiseCoprime(final int[] parts, final boolean singleton) {
    if (parts.length < 2) {
      return parts.length == 1 && (singleton || parts[0] == 1);
    }
    for (int k = 1; k < parts.length; ++k) {
      for (int j = 0; j < k; ++j) {
        if (Functions.GCD.i(parts[k], parts[j]) != 1) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Test the 1-based restricted growth condition, with a nonempty first part.
   * @param parts composition parts
   * @return whether the first occurrence of each value respects the condition
   */
  protected static boolean restrictedGrowth(final int[] parts) {
    int max = 0;
    for (final int value : parts) {
      if (value > max + 1L) {
        return false;
      }
      max = Math.max(max, value);
    }
    return parts.length > 0;
  }

  /**
   * Test for an integer geometric mean.
   * @param parts composition parts
   * @return whether the mean is defined and integral
   */
  protected static boolean integralGeometricMean(final int[] parts) {
    if (parts.length == 0) {
      return false;
    }
    final Z product = product(parts);
    return product.root(parts.length).pow(parts.length).equals(product);
  }

  /**
   * Multiply the composition parts.
   * @param parts composition parts
   * @return the product
   */
  protected static Z product(final int[] parts) {
    Z result = Z.ONE;
    for (final int value : parts) {
      result = result.multiply(value);
    }
    return result;
  }

  /**
   * Test whether the composition is an increasing interval.
   * @param parts composition parts
   * @return whether all successive differences are exactly one
   */
  protected static boolean increasingInterval(final int[] parts) {
    for (int k = 1; k < parts.length; ++k) {
      if (parts[k] - parts[k - 1] != 1) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test equality of the product and sum of the parts.
   * @param parts composition parts
   * @return whether the two statistics agree
   */
  protected static boolean equalProductAndSum(final int[] parts) {
    return product(parts).equals(Z.valueOf(Arrays.stream(parts).sum()));
  }
}
