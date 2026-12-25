package irvine.oeis.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Leaf colorings of unordered rooted trees, up to relabeling the colors.
 * @author Gregory Morse
 */
public final class LeafColoringOrbits {

  /** Weight and whether an internal vertex can have one child. */
  public enum Mode {
    /** Count leaves; every internal vertex has at least two children. */
    LEAVES,
    /** Count all vertices, with no restriction on the number of children. */
    VERTICES,
    /** Count all vertices; every internal vertex has at least two children. */
    REDUCED_VERTICES
  }

  private final Mode mMode;
  private final Map<List<Integer>, Action> mActions = new HashMap<>();

  /**
   * Choose the kind of rooted tree and the size statistic.
   * @param mode counting convention
   */
  public LeafColoringOrbits(final Mode mode) {
    mMode = mode;
  }

  private Action action(final List<Integer> cycles) {
    return mActions.computeIfAbsent(cycles, Action::new);
  }

  private final class Action {
    private final List<Integer> mCycles;
    private final List<Z> mCounts = new ArrayList<>();
    private final Map<Integer, Action> mPowers = new HashMap<>();
    private final Z mOrder;

    Action(final List<Integer> cycles) {
      mCycles = cycles;
      mOrder = cycles.stream().map(Z::valueOf).reduce(Z.ONE, Functions.LCM::z);
      mCounts.add(Z.ZERO);
      mCounts.add(Z.valueOf(cycles.stream().filter(k -> k == 1).count()));
    }

    private Action power(final int exponent) {
      if (exponent == 1) {
        return this;
      }
      return mPowers.computeIfAbsent(exponent, e -> {
        final List<Integer> cycles = new ArrayList<>();
        for (final int cycle : mCycles) {
          final int pieces = Functions.GCD.i(cycle, e);
          cycles.addAll(Collections.nCopies(pieces, cycle / pieces));
        }
        Collections.sort(cycles);
        return action(cycles);
      });
    }

    private Z orbits(final int size, final int period) {
      if (period == 1) {
        return fixed(size);
      }
      Z total = Z.ZERO;
      for (int d = 1; d <= period; ++d) {
        if (period % d == 0) {
          final int weight = Functions.MOBIUS.i(period / d);
          if (weight != 0) {
            total = total.signedAdd(weight > 0, power(d).fixed(size));
          }
        }
      }
      return total.divide(period);
    }

    private Z compute(final int size) {
      final int degree = mMode == Mode.LEAVES ? size : size - 1;
      final Z[] logarithmic = new Z[degree + 1];
      Arrays.fill(logarithmic, Z.ZERO);
      // Each orbit of children contributes a multiset factor of weight
      // (size of a child) times (length of the orbit of the child).
      for (int period = 1; period <= degree; ++period) {
        if (period == 1 || mOrder.mod(Z.valueOf(period)).isZero()) {
          for (int s = 1; s <= Math.min(size - 1, degree / period); ++s) {
            final int weight = s * period;
            final Z contribution = orbits(s, period).multiply(weight);
            if (!contribution.isZero()) {
              for (int k = weight; k <= degree; k += weight) {
                logarithmic[k] = logarithmic[k].add(contribution);
              }
            }
          }
        }
      }
      final Z[] coefficients = new Z[degree + 1];
      coefficients[0] = Z.ONE;
      for (int j = 1; j <= degree; ++j) {
        Z sum = Z.ZERO;
        for (int k = 1; k <= j; ++k) {
          if (!logarithmic[k].isZero()) {
            sum = sum.add(logarithmic[k].multiply(coefficients[j - k]));
          }
        }
        coefficients[j] = sum.divide(j);
      }
      return mMode == Mode.REDUCED_VERTICES ? coefficients[degree].subtract(fixed(size - 1)) : coefficients[degree];
    }

    private Z fixed(final int size) {
      while (size >= mCounts.size()) {
        mCounts.add(compute(mCounts.size()));
      }
      return mCounts.get(size);
    }
  }

  /**
   * Count inequivalent colorings with at most the given number of colors.
   * @param size size of the tree
   * @param colors number of allowed colors
   * @return the number of colorings
   */
  public Z atMost(final int size, final int colors) {
    if (colors == 0) {
      return Z.ZERO;
    }
    final Z factorial = Functions.FACTORIAL.z(colors);
    // Sum over conjugacy classes, with class size k! / product(d^m m!).
    final Z total = IntegerPartition.iterate(colors, Z.ZERO, (sum, p) -> {
      final List<Integer> cycles = new ArrayList<>(p.length);
      for (final int part : p) {
        cycles.add(part);
      }
      Collections.sort(cycles);
      final int[] multiplicities = new int[colors + 1];
      IntegerPartition.toCountForm(p, multiplicities);
      Z centralizer = Z.ONE;
      for (int d = 1; d <= colors; ++d) {
        final int count = multiplicities[d];
        if (count != 0) {
          centralizer = centralizer.multiply(Z.valueOf(d).pow(count)).multiply(Functions.FACTORIAL.z(count));
        }
      }
      return sum.add(action(cycles).fixed(size).multiply(factorial.divide(centralizer)));
    });
    return total.divide(factorial);
  }
}
