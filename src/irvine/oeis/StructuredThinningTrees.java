package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts labelled or cyclically ordered rooted trees with thinning limbs.
 * @author Gregory Morse
 */
public final class StructuredThinningTrees {

  /** Structure carried by the vertices or by the branches. */
  public enum Structure {
    /** A cyclic order of the branches at each vertex. */
    MOBILE,
    /** Labels without an ordering restriction. */
    LABELLED,
    /** Labels increasing on paths from the root. */
    INCREASING
  }

  private final Structure mStructure;
  private Z[] mCounts = {Z.ZERO, Z.ONE};

  /**
   * Construct the counter.
   * @param structure the branch or label convention
   */
  public StructuredThinningTrees(final Structure structure) {
    mStructure = structure;
  }

  private static Z[] zeros(final int length) {
    final Z[] counts = new Z[length];
    Arrays.fill(counts, Z.ZERO);
    return counts;
  }

  private Z fromForest(final Z[][] forest, final int k, final int m, final Z factorial) {
    if (mStructure == Structure.MOBILE) {
      // Burnside's lemma on the rotations of the k ordered branches.
      // A rotation with cycle length d repeats an ordered k/d-list d times.
      Z sum = Z.ZERO;
      for (int d = 1; d <= k; ++d) {
        if (k % d == 0 && m % d == 0) {
          sum = sum.add(forest[k / d][m / d].multiply(Functions.PHI.l(d)));
        }
      }
      return sum.divide(k);
    }
    // The branch labels are disjoint, so precisely k! orders represent
    // the same rooted labelled tree. The increasing root must be least.
    final Z ordered = forest[k][m];
    return (mStructure == Structure.LABELLED ? ordered.multiply(m + 1L) : ordered).divide(factorial);
  }

  private void extend(final int last) {
    final Z[] population = zeros(last + 1);
    population[1] = Z.ONE;
    Z factorial = Z.ONE;
    for (int k = 1; k < last; ++k) {
      factorial = factorial.multiply(k);
      final Z[][] forest = new Z[k + 1][];
      for (int j = 0; j <= k; ++j) {
        forest[j] = zeros(last);
      }
      forest[0][0] = Z.ONE;
      // At this degree, the population meets the thinning constraint.
      // The child forest at size m uses only trees of size at most m,
      // so its contribution at size m+1 cannot cause a self-dependency.
      for (int m = 1; m < last; ++m) {
        for (int j = 1, limit = Math.min(k, m); j <= limit; ++j) {
          Z sum = Z.ZERO;
          for (int s = 1; s <= m - j + 1; ++s) {
            final Z tail = forest[j - 1][m - s];
            if (!tail.isZero()) {
              Z term = population[s].multiply(tail);
              if (mStructure != Structure.MOBILE) {
                term = term.multiply(Binomial.binomial(m, s));
              }
              sum = sum.add(term);
            }
          }
          forest[j][m] = sum;
        }
        if (m >= k) {
          population[m + 1] = population[m + 1].add(fromForest(forest, k, m, factorial));
        }
      }
    }
    mCounts = population;
  }

  /**
   * Return the number of trees.
   * @param n number of vertices
   * @return the number of trees
   */
  public Z count(final long n) {
    final int size = Math.toIntExact(n);
    if (size >= mCounts.length) {
      extend(Math.toIntExact(Math.max(size, 3L * mCounts.length / 2)));
    }
    return mCounts[size];
  }
}
