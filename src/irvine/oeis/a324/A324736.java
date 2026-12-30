package irvine.oeis.a324;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A324736 Number of subsets of {1...n} containing all prime indices of the elements.
 * @author Gregory Morse
 */
public class A324736 extends AbstractSequence {

  protected enum Rule {
    DOWN, UP, NOT_ALL, NONE
  }

  private final Rule mRule;
  private final int mStates;
  private int mN;

  protected A324736(final int offset, final Rule rule, final boolean maximal) {
    super(offset);
    mRule = rule;
    mStates = maximal ? 3 : 2;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A324736() {
    this(0, Rule.DOWN, false);
  }

  // State 1 means present, 0 absent. For maximal subsets use
  // inclusion-exclusion on absent elements which can still be added:
  // state 2 marks such an element and carries weight -1.
  private boolean valid(final int state, final int[] indices, final int[] assigned) {
    int missing = 0;
    boolean marked = false;
    for (final int j : indices) {
      final int x = assigned[j];
      if (x != 1) {
        ++missing;
        marked |= x == 2;
      }
      if (mRule == Rule.NONE && ((state == 1 && x != 0) || (state == 2 && x == 1))) {
        return false;
      }
    }
    switch (mRule) {
      case DOWN:
        return state == 0 || missing == 0;
      case UP:
        return state == 1 || missing != 0;
      case NOT_ALL:
        return state == 0 || (missing != 0 && !(state == 1 && missing == 1 && marked));
      default:
        return true;
    }
  }

  private Z count(final int[][] indices, final int[] assigned, final int fixed, final int k) {
    if (k <= fixed) {
      Z sum = Z.ZERO;
      for (int s = 0; s < mStates; ++s) {
        assigned[k] = s;
        if (k == 1 || valid(s, indices[k], assigned)) {
          final Z t = count(indices, assigned, fixed, k + 1);
          sum = s == 2 ? sum.subtract(t) : sum.add(t);
        }
      }
      return sum;
    }
    // Each number has at most one prime factor above sqrt(n).
    // With the smaller indices fixed, sum up the resulting forest
    // from the leaves, conditioning each subtree on its parent.
    final Z[][] ways = new Z[mN + 1][mStates];
    for (int i = fixed + 1; i <= mN; ++i) {
      Arrays.fill(ways[i], Z.ONE);
    }
    Z total = Z.ONE;
    for (int i = mN; i > fixed; --i) {
      int parent = 0;
      for (final int j : indices[i]) {
        if (j > fixed) {
          parent = j;
        }
      }
      for (int p = 0; p < (parent == 0 ? 1 : mStates); ++p) {
        assigned[parent] = p;
        Z sum = Z.ZERO;
        for (int s = 0; s < mStates; ++s) {
          if (valid(s, indices[i], assigned)) {
            sum = s == 2 ? sum.subtract(ways[i][s]) : sum.add(ways[i][s]);
          }
        }
        if (parent == 0) {
          total = total.multiply(sum);
        } else {
          ways[parent][p] = ways[parent][p].multiply(sum);
        }
      }
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final int[][] indices = new int[mN + 1][];
    for (int i = 2; i <= mN; ++i) {
      final Z[] primes = Jaguar.factor(i).toZArray();
      indices[i] = new int[primes.length];
      for (int j = 0; j < primes.length; ++j) {
        indices[i][j] = Functions.PRIME_PI.i(primes[j]);
      }
    }
    return count(indices, new int[mN + 1], Math.max(1, Functions.PRIME_PI.i(Functions.SQRT.i(mN))), getOffset() + 1);
  }
}
