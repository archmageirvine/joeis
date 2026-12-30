package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.util.Permutation;

/**
 * Partitions of multisets with multiplicities given by the prime indices of n.
 * @author Gregory Morse
 */
public class MultisetPartitions extends Sequence1 {

  /** Allowed parts. */
  protected enum Part {
    /** All multisets. */
    ANY,
    /** No repeated letter. */
    SET,
    /** Sets of size at least two. */
    NONSINGLETON,
    /** At least two different letters. */
    MIXED,
    /** Two letters. */
    PAIR,
    /** Two distinct letters. */
    EDGE
  }

  /** Weight of each part type. */
  protected enum Weight {
    /** Arbitrary multiplicity. */
    ORDINARY,
    /** At most one copy. */
    STRICT,
    /** Sign by number of parts. */
    SIGNED,
    /** At most one copy and sign by number of parts. */
    SIGNED_STRICT
  }

  private final Part mPart;
  private final Weight mWeight;
  private final boolean mUnlabeled;
  private long mN = 0;

  /**
   * Construct the sequence.
   * @param part restriction on individual parts
   * @param weight multiplicity and sign
   * @param unlabeled identify partitions under relabeling
   */
  protected MultisetPartitions(final Part part, final Weight weight, final boolean unlabeled) {
    mPart = part;
    mWeight = weight;
    mUnlabeled = unlabeled;
  }

  private boolean accept(final int[] part) {
    int size = 0;
    int support = 0;
    for (final int v : part) {
      size += v;
      if (v != 0) {
        ++support;
      }
    }
    switch (mPart) {
      case SET:
        return size == support;
      case NONSINGLETON:
        return size == support && size > 1;
      case MIXED:
        return support > 1;
      case PAIR:
        return size == 2;
      case EDGE:
        return size == 2 && support == 2;
      default:
        return true;
    }
  }

  private static boolean fits(final int[] state, final int[] part) {
    for (int i = 0; i < state.length; ++i) {
      if (state[i] < part[i]) {
        return false;
      }
    }
    return true;
  }

  private Z fixed(final int[][] states, final int[] image) {
    final int last = states.length - 1;
    final Z[] counts = new Z[states.length];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    final boolean strict = mWeight == Weight.STRICT || mWeight == Weight.SIGNED_STRICT;
    final boolean signed = mWeight == Weight.SIGNED || mWeight == Weight.SIGNED_STRICT;
    final boolean[] seen = new boolean[states.length];
    for (int i = 1; i <= last; ++i) {
      if (!seen[i] && accept(states[i])) {
        // A fixed partition uses every part in this orbit equally often.
        final int[] part = new int[states[i].length];
        int j = i;
        int length = 0;
        do {
          seen[j] = true;
          ++length;
          for (int k = 0; k < part.length; ++k) {
            part[k] += states[j][k];
          }
          j = image == null ? i : image[j];
        } while (j != i);
        if (fits(states[last], part)) {
          int shift = 0;
          for (int k = 0; k < part.length; ++k) {
            shift = shift * (states[last][k] + 1) + part[k];
          }
          // Descending updates use a part orbit at most once.
          for (int r = shift; r <= last; ++r) {
            final int t = strict ? last - (r - shift) : r;
            if (fits(states[t], part)) {
              final Z c = counts[t - shift];
              counts[t] = signed && (length & 1) != 0 ? counts[t].subtract(c) : counts[t].add(c);
            }
          }
        }
      }
    }
    return counts[last];
  }

  private static boolean preserves(final int[] p, final int[] perm) {
    for (int i = 0; i < p.length; ++i) {
      if (p[i] != p[perm[i]]) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count unrestricted multiset partitions for the given multiplicities.
   * @param p multiplicities
   * @return number of partitions
   */
  public static Z unrestricted(final int[] p) {
    return new MultisetPartitions(Part.ANY, Weight.ORDINARY, false).count(p);
  }

  Z count(final int[] p) {
    int size = 1;
    for (final int v : p) {
      size = Math.multiplyExact(size, v + 1);
    }
    final int[][] states = new int[size][p.length];
    for (int i = 0; i < size; ++i) {
      int t = i;
      for (int j = p.length - 1; j >= 0; --j) {
        states[i][j] = t % (p[j] + 1);
        t /= p[j] + 1;
      }
    }
    if (!mUnlabeled || p.length < 2) {
      return fixed(states, null);
    }
    // Burnside over permutations of letters of equal multiplicity.
    final Permutation perms = new Permutation(p.length);
    int[] perm;
    long order = 0;
    Z sum = Z.ZERO;
    while ((perm = perms.next()) != null) {
      if (preserves(p, perm)) {
        ++order;
        final int[] image = new int[size];
        for (int i = 1; i < size; ++i) {
          for (int j = 0; j < p.length; ++j) {
            image[i] = image[i] * (p[j] + 1) + states[i][perm[j]];
          }
        }
        sum = sum.add(fixed(states, image));
      }
    }
    return sum.divide(order);
  }

  @Override
  public Z next() {
    return count(HeinzPartitionSequence.partition(++mN));
  }
}
