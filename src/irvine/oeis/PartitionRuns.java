package irvine.oeis;

import java.util.Arrays;
import java.util.function.Predicate;

/**
 * Conditions obtained by iterating the run lengths of a partition.
 * @author Gregory Morse
 */
public enum PartitionRuns implements Predicate<int[]> {
  /** Multiplicities are nonincreasing at every step. */
  STRONG,
  /** Multiplicities are nondecreasing at every step. */
  CO_STRONG,
  /** Nonincreasing with reversal at each step. */
  ALTERNATE,
  /** Nondecreasing with reversal at each step. */
  CO_ALTERNATE,
  /** Each level covers an initial interval, with sorted multiplicities. */
  SUPERNORMAL,
  /** Like supernormal, but any constant partition terminates the test. */
  UNIFORM,
  /** Start testing normality at the sorted multiplicities. */
  FULL,
  /** No level before termination is normal. */
  ABNORMAL,
  /** Start testing normality at the run lengths, stopping at all ones. */
  WIDE,
  /** Normal at every level, stopping at all ones. */
  NORMAL,
  /** Normal and totally co-strong. */
  NORMAL_CO_STRONG,
  /** Normal and totally strong. */
  NORMAL_STRONG,
  /** Normal and alternately co-strong. */
  NORMAL_CO_ALTERNATE,
  /** Normal and alternately strong. */
  NORMAL_ALTERNATE,
  /** Normal and totally strong, stopping at a singleton. */
  NARROW_STRONG;

  private static boolean normal(final int[] p) {
    final boolean[] seen = new boolean[p.length + 1];
    int distinct = 0;
    int max = 0;
    for (final int v : p) {
      if (v > p.length) {
        return false;
      }
      if (!seen[v]) {
        ++distinct;
        seen[v] = true;
        max = Math.max(max, v);
      }
    }
    return max == distinct;
  }

  private static int[] lengths(final int[] p) {
    int size = 1;
    for (int i = 1; i < p.length; ++i) {
      if (p[i] != p[i - 1]) {
        ++size;
      }
    }
    final int[] r = new int[size];
    int k = 0;
    for (int i = 0; i < p.length; ++i) {
      if (i > 0 && p[i] != p[i - 1]) {
        ++k;
      }
      ++r[k];
    }
    return r;
  }

  @Override
  public boolean test(final int[] p) {
    if (p.length == 0) {
      return this != ABNORMAL;
    }
    if (this == ABNORMAL) {
      if (normal(p)) {
        return false;
      }
      if (p.length == 1) {
        return true;
      }
      final int[] r = lengths(p);
      Arrays.sort(r);
      return test(r);
    }
    if (this == NARROW_STRONG && p.length == 1) {
      return true;
    }
    return accept(lengths(p), normal(p));
  }

  // The run lengths suffice when normality of the parts is already known.
  boolean accept(final int[] r, final boolean normal) {
    switch (this) {
      case FULL:
        Arrays.sort(r);
        return (normal && r.length == 1) || SUPERNORMAL.test(r);
      case UNIFORM:
      case SUPERNORMAL:
        if (r.length == 1) {
          return this == UNIFORM || normal;
        }
        Arrays.sort(r);
        return normal && test(r);
      case WIDE:
        return (normal && r.length == 1) || NORMAL.test(r);
      case NORMAL:
        return normal && (r.length == 1 || test(r));
      default:
        final boolean unrestricted = this == STRONG || this == CO_STRONG || this == ALTERNATE || this == CO_ALTERNATE;
        if (!unrestricted && !normal) {
          return false;
        }
        if (r.length == 1) {
          return true;
        }
        final boolean increasing = this == CO_STRONG || this == CO_ALTERNATE || this == NORMAL_CO_STRONG || this == NORMAL_CO_ALTERNATE;
        if (!HeinzPartitionSequence.ordered(r, increasing, false)) {
          return false;
        }
        if (this == ALTERNATE || this == CO_ALTERNATE || this == NORMAL_ALTERNATE || this == NORMAL_CO_ALTERNATE) {
          for (int i = 0, j = r.length - 1; i < j; ++i, --j) {
            final int t = r[i];
            r[i] = r[j];
            r[j] = t;
          }
        }
        return test(r);
    }
  }
}
