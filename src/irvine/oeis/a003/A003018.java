package irvine.oeis.a003;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003018 Number of distinct values taken by 3^3^...^3 (with n 3's and parentheses inserted in all possible ways).
 * @author Gregory Morse
 */
public class A003018 extends Sequence1 {

  private final int mBase;
  private final List<List<Integer>> mTrees = new ArrayList<>();
  private final List<Integer> mWeights = new ArrayList<>();
  private final Map<List<Integer>, Integer> mIds = new HashMap<>();
  private final Map<Integer, Integer> mPrevious = new HashMap<>();
  private final Map<Integer, Z> mPowers = new HashMap<>();
  private int mN = 0;
  private Z mMask;

  /**
   * Construct the sequence for a given integer base.
   * @param base base of the tower
   */
  public A003018(final int base) {
    if (base < 2) {
      throw new IllegalArgumentException();
    }
    mBase = base;
  }

  /** Construct the sequence. */
  public A003018() {
    this(3);
  }

  // Write each expression as b^(b^e). Combining two expressions
  // replaces e by e + b^f. Store e as a sorted list of the positions
  // of its base-b digits, repeated according to multiplicity.
  private void trees(final int weight, final int left, final int start, final List<Integer> digits) {
    if (left == 0) {
      final List<Integer> tree = List.copyOf(digits);
      mIds.put(tree, mTrees.size());
      mTrees.add(tree);
      mWeights.add(weight);
      return;
    }
    for (int i = start; i < mTrees.size() && mWeights.get(i) <= left; ++i) {
      if (Collections.frequency(digits, i) < mBase - 1) {
        digits.add(i);
        trees(weight, left - mWeights.get(i), i, digits);
        digits.remove(digits.size() - 1);
      }
    }
  }

  private int successor(final int index) {
    final List<Integer> digits = new ArrayList<>(mTrees.get(index));
    int pos = 0;
    while (Collections.frequency(digits, pos) == mBase - 1) {
      digits.removeAll(Collections.singleton(pos));
      pos = successor(pos);
    }
    digits.add(pos);
    Collections.sort(digits);
    return mIds.get(digits);
  }

  // Bit k represents an attainable cost of k symbols.
  private Z combine(final Z a, final Z b) {
    Z res = Z.ZERO;
    Z bits = a;
    while (!bits.isZero()) {
      final int k = bits.getLowestSetBit();
      res = res.or(b.shiftLeft(k));
      bits = bits.clearBit(k);
    }
    return res.and(mMask);
  }

  // A single power b^e is either supplied directly or carried from
  // b copies of b^(e-1). The latter is possible only for small positions.
  private Z power(final int index) {
    final Z cached = mPowers.get(index);
    if (cached != null) {
      return cached;
    }
    Z sizes = Z.TWO;
    for (final int i : mTrees.get(index)) {
      sizes = combine(sizes, power(i));
    }
    final Integer prev = mPrevious.get(index);
    if (prev != null) {
      Z carry = Z.ONE;
      for (int j = 0; j < mBase; ++j) {
        carry = combine(carry, power(prev));
      }
      sizes = sizes.or(carry);
    }
    mPowers.put(index, sizes);
    return sizes;
  }

  private Map<Z, Z> append(final Map<Z, Z> counts, final Z atom, final Z choices, final int limit) {
    final Map<Z, Z> result = new HashMap<>(counts);
    Z ways = Z.ONE;
    Z sizes = Z.ONE;
    for (int k = 0; k < limit; ++k) {
      sizes = combine(sizes, atom);
      if (sizes.isZero()) {
        break;
      }
      ways = ways.multiply(choices.add(k)).divide(k + 1);
      for (final Map.Entry<Z, Z> e : counts.entrySet()) {
        final Z s = combine(sizes, e.getKey());
        if (!s.isZero()) {
          result.merge(s, ways.multiply(e.getValue()), Z::add);
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    mMask = Z.ONE.shiftLeft(++mN).subtract(1);
    final int small = (mN - 1) / mBase;
    // Carrying never increases the minimum cost: a successor needs
    // at most one extra symbol. Only enumerate possible carry sources
    // and their successors, not the much larger set of all values.
    for (int k = mWeights.isEmpty() ? 1 : mWeights.get(mWeights.size() - 1) + 1; k <= small + 1; ++k) {
      trees(k, k - 1, 0, new ArrayList<>());
    }
    mPowers.clear();
    for (int i = 0; i < mTrees.size() && mWeights.get(i) <= small; ++i) {
      mPrevious.put(successor(i), i);
    }
    Map<Z, Z> counts = new HashMap<>();
    counts.put(Z.ONE, Z.ONE);
    for (int i = 0; i < mTrees.size() && mWeights.get(i) < mN; ++i) {
      counts = append(counts, power(i), Z.ONE, mBase - 1);
    }
    // Higher positions cannot carry. Group them by their attainable
    // sizes and count multisets, in order of increasing minimum cost.
    for (int k = small + 2; k < mN; ++k) {
      final Map<Z, Z> prior = counts;
      for (final Map.Entry<Z, Z> e : prior.entrySet()) {
        if (e.getKey().getLowestSetBit() == k - 1) {
          counts = append(counts, e.getKey().multiply2(), e.getValue(), mBase - 1);
        }
      }
    }
    return counts.entrySet().stream().filter(e -> e.getKey().testBit(mN - 1)).map(Map.Entry::getValue).reduce(Z.ZERO, Z::add);
  }
}
