package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts modular digit arrays using permutations of columns with equal row weights.
 * @author Gregory Morse
 */
public class ExchangeableModularLineArray extends ModularLineArray {

  private static final class Rule {
    private final int mModulus;
    private final int mTarget;
    private final boolean mEqual;

    private Rule(final int modulus, final int target, final boolean equal) {
      mModulus = modulus;
      mTarget = target;
      mEqual = equal;
    }

    private boolean accepts(final int residue) {
      return (residue == mTarget) == mEqual;
    }
  }

  private final int mAlphabet;
  private final int mBase;
  private final Rule mRows;
  private final Rule mColumns;
  private final Map<Integer, Plan> mForward = new HashMap<>();
  private final Map<Integer, Plan> mTranspose = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of digits starting with zero
   * @param base positional base
   * @param rowMod row modulus
   * @param rowResidue required or excluded row residue
   * @param rowEqual whether the row residue is required
   * @param colMod column modulus
   * @param colResidue required or excluded column residue
   * @param colEqual whether the column residue is required
   */
  public ExchangeableModularLineArray(final int offset, final int row, final int col, final int alphabet, final int base,
                                     final int rowMod, final int rowResidue, final boolean rowEqual,
                                     final int colMod, final int colResidue, final boolean colEqual) {
    super(offset, row, col, alphabet, base, rowMod, rowResidue, rowEqual, colMod, colResidue, colEqual);
    mAlphabet = alphabet;
    mBase = base;
    mRows = new Rule(rowMod, rowResidue, rowEqual);
    mColumns = new Rule(colMod, colResidue, colEqual);
  }

  private final class Plan {
    private final int mWidth;
    private final Rule mRowRule;
    private final Rule mColRule;
    private final int[] mWeight;
    private final int[] mEnd;
    private final double mOrbitCost;
    private Strip mStrip;

    private Plan(final int width, final Rule rowRule, final Rule colRule) {
      mWidth = width;
      mRowRule = rowRule;
      mColRule = colRule;
      final Map<Integer, Integer> weights = new TreeMap<>();
      long weight = 1 % rowRule.mModulus;
      for (int j = 0; j < width; ++j) {
        weights.merge((int) weight, 1, Integer::sum);
        weight = weight * mBase % rowRule.mModulus;
      }
      mWeight = new int[width];
      mEnd = new int[width];
      double orbits = 0;
      int start = 0;
      for (final Map.Entry<Integer, Integer> e : weights.entrySet()) {
        final int length = e.getValue();
        Arrays.fill(mWeight, start, start + length, e.getKey());
        Arrays.fill(mEnd, start, start + length, start + length);
        for (int j = 1; j <= length; ++j) {
          orbits += Math.log((colRule.mModulus - 1.0 + j) / j);
        }
        start += length;
      }
      // Estimate work only to select an exact algorithm. An orbit can
      // still enumerate an entire row if all of its old residues differ.
      final double choices = width * Math.log(mAlphabet);
      mOrbitCost = weights.size() == width || colRule.mModulus > Character.MAX_VALUE + 1
        ? Double.POSITIVE_INFINITY : orbits + choices;
    }

    private Z count(final int n) {
      if (mStrip == null) {
        mStrip = new Strip(this);
      }
      return mStrip.a(n);
    }
  }

  private final class Strip extends MemorySequence {
    private final Plan mPlan;
    private final int[][] mColNext;
    private final List<Z[]> mChoose = new ArrayList<>();
    private Map<String, Z> mProfile;

    private Strip(final Plan plan) {
      super(1);
      mPlan = plan;
      mColNext = new int[plan.mColRule.mModulus][mAlphabet];
      for (int c = 0; c < mColNext.length; ++c) {
        for (int d = 0; d < mAlphabet; ++d) {
          mColNext[c][d] = (int) (((long) mBase * c + d) % mColNext.length);
        }
      }
      int size = 0;
      for (int j = 0; j < plan.mWidth; j = plan.mEnd[j]) {
        size = Math.max(size, plan.mEnd[j] - j);
      }
      for (int n = 0; n <= size; ++n) {
        final Z[] choices = new Z[n + 1];
        for (int k = 0; k <= n; ++k) {
          choices[k] = Binomial.binomial(n, k);
        }
        mChoose.add(choices);
      }
      mProfile = Map.of(new String(new char[plan.mWidth]), Z.ONE);
    }

    private final class RowTransition {
      private final Map<String, Z> mNext = new HashMap<>();
      private final char[] mRow = new char[mPlan.mWidth];
      private String mOld;

      private void extend(final int position, final int residue, final Z count) {
        if (position == mRow.length) {
          if (mPlan.mRowRule.accepts(residue)) {
            final char[] sorted = mRow.clone();
            for (int j = 0; j < sorted.length; j = mPlan.mEnd[j]) {
              Arrays.sort(sorted, j, mPlan.mEnd[j]);
            }
            mNext.merge(new String(sorted), count, Z::add);
          }
          return;
        }
        final int c = mOld.charAt(position);
        int end = position + 1;
        while (end < mPlan.mEnd[position] && mOld.charAt(end) == c) {
          ++end;
        }
        distribute(position, position, end, 0, residue, count);
      }

      private void distribute(final int start, final int position, final int end, final int digit,
                              final int residue, final Z count) {
        final int successor = mColNext[mOld.charAt(start)][digit];
        final long contribution = (long) mPlan.mWeight[start] * digit;
        final int first = digit + 1 == mAlphabet ? end : position;
        // Positions with the same old residue are interchangeable. Count
        // the distinct digit assignments represented by each digit histogram.
        for (int j = first; j <= end; ++j) {
          Arrays.fill(mRow, position, j, (char) successor);
          final int r = (int) ((residue + contribution * (j - position)) % mPlan.mRowRule.mModulus);
          final Z ways = mChoose.get(j - start)[j - position];
          final Z weighted = Z.ONE.equals(ways) ? count : count.multiply(ways);
          if (j == end) {
            extend(end, r, weighted);
          } else {
            distribute(start, j, end, digit + 1, r, weighted);
          }
        }
      }
    }

    @Override
    protected Z computeNext() {
      final RowTransition update = new RowTransition();
      for (final Map.Entry<String, Z> e : mProfile.entrySet()) {
        update.mOld = e.getKey();
        update.extend(0, 0, e.getValue());
      }
      mProfile = update.mNext;
      Z total = Z.ZERO;
      for (final Map.Entry<String, Z> e : mProfile.entrySet()) {
        final String state = e.getKey();
        int j = 0;
        while (j < state.length() && mPlan.mColRule.accepts(state.charAt(j))) {
          ++j;
        }
        if (j == state.length()) {
          total = total.add(e.getValue());
        }
      }
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n < 1 || k < 1) {
      return super.matrixElement(n, k);
    }
    final double rowChoices = Math.log(mAlphabet);
    double best = Math.min(k * Math.log(mColumns.mModulus) + Math.log(mRows.mModulus * (double) mAlphabet * k),
      n * Math.log(mRows.mModulus) + Math.log(mColumns.mModulus * (double) mAlphabet * n));
    Plan chosen = null;
    int rows = n;
    // Visit the shorter width first. Use the bound from its estimate to
    // avoid constructing plans for the growing dimension of a fixed strip.
    for (final boolean transpose : new boolean[] {n < k, n >= k}) {
      final int width = transpose ? n : k;
      if (width * rowChoices < best) {
        final Plan p = transpose ? mTranspose.computeIfAbsent(n, w -> new Plan(w, mColumns, mRows))
          : mForward.computeIfAbsent(k, w -> new Plan(w, mRows, mColumns));
        if (p.mOrbitCost < best) {
          best = p.mOrbitCost;
          chosen = p;
          rows = transpose ? k : n;
        }
      }
    }
    return chosen == null ? super.matrixElement(n, k) : chosen.count(rows);
  }
}
