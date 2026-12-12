package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts words of prescribed uniform multiplicity with bounded adjacent steps.
 * @author Gregory Morse
 */
public class BoundedStepPermutations extends Sequence0 {
  private final int mCopies;
  private final int mStep;
  private final BandForest mForest;
  private final Z mCopyFactorial;
  private Z mDivisor = Z.ONE;
  private int mN = -1;

  /**
   * Vary the size of the alphabet while keeping the step and multiplicity fixed.
   * @param copies copies of each letter
   * @param step largest allowed step
   */
  protected BoundedStepPermutations(final int copies, final int step) {
    if (copies <= 0 || step < 0) {
      throw new IllegalArgumentException();
    }
    mCopies = copies;
    mStep = step;
    mCopyFactorial = Functions.FACTORIAL.z(copies);
    mForest = step >= 2 && ((long) step + 1) * copies <= (copies == 2 ? 12 : 10) && (copies != 1 || step < 5)
      ? new BandForest(copies, step) : null;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mForest == null) {
      return count(mN, mCopies, mStep);
    }
    Z cycles = Z.ZERO;
    for (int k = 0; k < mCopies; ++k) {
      cycles = mForest.append(k + 1 == mCopies);
    }
    mDivisor = mDivisor.multiply(mCopyFactorial);
    // A one-letter one-copy word corresponds to a doubled dummy edge.
    return mN == 1 ? Z.ONE : cycles.multiply2().divide(mDivisor);
  }

  // For a unit step, collapse the equal-letter runs. The last exit from
  // a vertex other than the final one must point toward the final vertex.
  static Z onLine(final int letters, final int copies) {
    final Z[] binomial = new Z[copies];
    for (int x = 0; x < copies; ++x) {
      binomial[x] = Functions.BINOMIAL.z(copies - 1, x);
    }
    // Restrict start <= end and double exactly the strictly ordered cases.
    // Phases: before start, between start and end, after end.
    final Z[][] phases = new Z[3][copies + 1];
    for (final Z[] p : phases) {
      Arrays.fill(p, Z.ZERO);
    }
    phases[0][0] = Z.ONE;
    final Z[][] input = new Z[3][copies];
    for (int i = 0; i < letters; ++i) {
      for (int x = 0; x < copies; ++x) {
        input[0][x] = phases[0][x];
        input[1][x] = phases[0][x].add(phases[1][x]);
        input[2][x] = phases[0][x].add(phases[1][x].multiply2()).add(phases[2][x + 1]);
      }
      if (i + 1 == letters) {
        Z total = Z.ZERO;
        for (int x = 0; x < copies; ++x) {
          total = total.add(input[2][x].multiply(binomial[x]));
        }
        return total;
      }
      for (int phase = 0; phase < 3; ++phase) {
        final Z[] p = phases[phase];
        Arrays.fill(p, Z.ZERO);
        // The local weights are multinomials in the two crossing counts.
        // Their Pascal transform can be advanced by addition only.
        for (int k = 0; k < copies; ++k) {
          final int back = copies - 1 - k + (phase == 0 ? 1 : 0);
          if (back != 0 || phase == 1) {
            p[back] = input[phase][0].multiply(binomial[k]);
          }
          for (int x = 0; x + k + 1 < copies; ++x) {
            input[phase][x] = input[phase][x].add(input[phase][x + 1]);
          }
        }
      }
    }
    return Z.ONE;
  }

  private static int field(final long state, final int slot) {
    return (int) (state >>> (slot << 2)) & 15;
  }

  private static long nibble(final int slot) {
    return 15L << (slot << 2);
  }

  private static long connect(final long state, final int u, final int v) {
    final int a = field(state, u) - 1;
    final int b = field(state, v) - 1;
    final long rest = state & ~(nibble(u) | nibble(v) | nibble(a) | nibble(b));
    return rest | ((long) (b + 1) << (a << 2)) | ((long) (a + 1) << (b << 2));
  }

  // Adjoin a universal vertex, root a Hamilton cycle there, then remove
  // it to give an oriented Hamilton path. A nibble records an endpoint's
  // mate, its own slot for an isolated vertex, or zero when saturated.
  private static final class BandForest {
    private final int mWidth;
    private final int mCopies;
    private final int mStep;
    private final int mStepMask;
    private int mVertex;
    private Map<Long, Z> mStates = new HashMap<>();

    private BandForest(final int copies, final int step) {
      this(copies, step, -1);
    }

    private BandForest(final int copies, final int step, final int stepMask) {
      mWidth = (step + 1) * copies;
      mCopies = copies;
      mStep = step;
      mStepMask = stepMask;
      mStates.put(1L, Z.ONE); // The universal vertex is in slot zero.
    }

    private static long write(final long state, final int slot, final int digit) {
      return (state & ~nibble(slot)) | ((long) digit << (slot << 2));
    }

    private static long exchange(final long state, final int u, final int v) {
      final int a = field(state, u) - 1;
      final int b = field(state, v) - 1;
      long result = write(write(state, u, b == v ? u + 1 : b == u ? v + 1 : b + 1),
        v, a == u ? v + 1 : a == v ? u + 1 : a + 1);
      if (a >= 0 && a != u && a != v) {
        result = write(result, a, v + 1);
      }
      if (b >= 0 && b != u && b != v) {
        result = write(result, b, u + 1);
      }
      return result;
    }

    private static int rank(final long state, final int slot) {
      final int mate = field(state, slot) - 1;
      return mate < 0 ? 0 : mate == slot ? 1 : 2 + (mate + 1) / 2;
    }

    private long canonical(final long state, final int partial) {
      long result = state;
      for (int u = 1; u < mWidth; u += 2) {
        if (u != partial && rank(result, u) > rank(result, u + 1)) {
          result = exchange(result, u, u + 1);
        }
      }
      // The only remaining ambiguity is between two parallel mate
      // edges at the same pair of letter groups. Put them in order.
      for (int u = 1; u < mWidth; u += 2) {
        if (u != partial) {
          final int a = field(result, u);
          final int b = field(result, u + 1);
          if (a > b && b > u + 2 && a / 2 == b / 2) {
            result = exchange(result, b - 1, a - 1);
          }
        }
      }
      return result;
    }

    private void store(final Map<Long, Z> out, final long key, final long retiring, final int partial, final Z weight) {
      if ((key & retiring) == 0) {
        final long label = mCopies == 2 && mWidth >= 10 ? canonical(key, partial) : key;
        out.merge(label, weight, Z::add);
      }
    }

    private Z append(final boolean term) {
      final int i = mVertex++;
      final int slot = 1 + i % mWidth;
      final int partial = (i & 1) == 0 ? slot : -1;
      final int oldest = Math.max(0, i / mCopies - mStep) * mCopies;
      int neighbors = 1;
      for (int j = oldest; j < i; ++j) {
        if (mStepMask == -1 || (mStepMask & (1 << (i / mCopies - j / mCopies))) != 0) {
          neighbors |= 1 << (1 + j % mWidth);
        }
      }
      long retiring = 0;
      if (i % mCopies == mCopies - 1 && i / mCopies >= mStep) {
        for (int j = oldest; j < oldest + mCopies; ++j) {
          retiring |= nibble(1 + j % mWidth);
        }
      }
      Z cycles = Z.ZERO;
      final Map<Long, Z> out = new HashMap<>();
      for (final Map.Entry<Long, Z> entry : mStates.entrySet()) {
        final long previous = entry.getKey();
        final long initial = previous | ((long) (slot + 1) << (slot << 2));
        final Z weight = entry.getValue();
        store(out, initial, retiring, partial, weight);
        for (int available = neighbors; available != 0; available &= available - 1) {
          final int u = Integer.numberOfTrailingZeros(available);
          if (field(previous, u) == 0) {
            continue;
          }
          final long once = connect(initial, u, slot);
          store(out, once, retiring, partial, weight);
          for (int rest = available & (available - 1); rest != 0; rest &= rest - 1) {
            final int v = Integer.numberOfTrailingZeros(rest);
            if (field(once, v) != 0) {
              if (field(once, v) == slot + 1) {
                // Closing an earlier cycle would leave no attachment point.
                if (term && (once & ~(nibble(v) | nibble(slot))) == 0) {
                  cycles = cycles.add(weight);
                }
              } else {
                store(out, connect(once, v, slot), retiring, partial, weight);
              }
            }
          }
        }
      }
      mStates = out;
      return cycles;
    }
  }

  /**
   * Count permutations with adjacent absolute differences in the given set.
   * @param offset first size, either zero or one
   * @param steps allowed positive differences, each at most 13
   * @return the successive exact path counts
   */
  public static Sequence withAllowedSteps(final int offset, final int... steps) {
    if (offset < 0 || offset > 1 || steps.length == 0) {
      throw new IllegalArgumentException();
    }
    int stepMask = 0;
    int maximum = 0;
    for (final int d : steps) {
      if (d <= 0 || d > 13) {
        throw new IllegalArgumentException("Invalid step: " + d);
      }
      stepMask |= 1 << d;
      maximum = Math.max(maximum, d);
    }
    final BandForest forest = new BandForest(1, maximum, stepMask);
    return new AbstractSequence(offset) {
      private int mN = offset;

      @Override
      public Z next() {
        if (mN++ == 0) {
          return Z.ONE;
        }
        final Z cycles = forest.append(true);
        return mN == 2 ? Z.ONE : cycles.multiply2();
      }
    };
  }

  static Z labelledPaths(final int letters, final int copies, final int step) {
    final BandForest forest = new BandForest(copies, step);
    final int total = letters * copies;
    Z cycles = Z.ZERO;
    for (int i = 1; i <= total; ++i) {
      cycles = forest.append(i == total);
    }
    return cycles.multiply2();
  }

  private static final class Subsets {
    private final long[] mMemo;
    private final int[] mNeighbors;

    private Subsets(final int n, final int step) {
      mMemo = new long[n << n];
      mNeighbors = new int[n];
      for (int i = 0; i < n; ++i) {
        for (int j = Math.max(0, i - step); j <= Math.min(n - 1, i + step); ++j) {
          mNeighbors[i] |= 1 << j;
        }
      }
    }

    private long count(final int unused, final int last) {
      if (unused == 0) {
        return 1;
      }
      final int p = unused * mNeighbors.length + last;
      final long hit = mMemo[p];
      if (hit != 0) {
        return hit - 1;
      }
      long total = 0;
      for (int candidates = unused & mNeighbors[last]; candidates != 0; candidates &= candidates - 1) {
        final int bit = candidates & -candidates;
        total += count(unused ^ bit, Integer.numberOfTrailingZeros(bit));
      }
      mMemo[p] = total + 1;
      return total;
    }
  }

  private static final class Words {
    private final Z[] mPowers;
    private final Z[] mDense;
    private final Map<Z, Z> mMemo = new HashMap<>();
    private final int[] mCounts;
    private final int mStep;

    private Words(final int n, final int copies, final int step) {
      mCounts = new int[n];
      Arrays.fill(mCounts, copies);
      mStep = step;
      mPowers = new Z[n + 1];
      mPowers[0] = Z.ONE;
      for (int i = 0; i < n; ++i) {
        mPowers[i + 1] = mPowers[i].multiply((long) copies + 1);
      }
      final Z slots = mPowers[n].multiply(n);
      mDense = slots.compareTo(Z.valueOf(2500000)) <= 0 ? new Z[slots.intValueExact()] : null;
    }

    private Z count(final Z unused, final int last) {
      if (unused.isZero()) {
        return Z.ONE;
      }
      final Z key = unused.multiply(mCounts.length).add(last);
      final Z hit = mDense == null ? mMemo.get(key) : mDense[key.intValue()];
      if (hit != null) {
        return hit;
      }
      Z total = Z.ZERO;
      for (int x = Math.max(0, last - mStep); x <= Math.min(mCounts.length - 1, last + mStep); ++x) {
        if (mCounts[x] != 0) {
          --mCounts[x];
          total = total.add(count(unused.subtract(mPowers[x]), x));
          ++mCounts[x];
        }
      }
      if (mDense == null) {
        mMemo.put(key, total);
      } else {
        mDense[key.intValue()] = total;
      }
      return total;
    }

    private Z count() {
      final Z all = mPowers[mCounts.length].subtract(1);
      Z total = Z.ZERO;
      for (int x = 0; x < (mCounts.length + 1) / 2; ++x) {
        --mCounts[x];
        final Z value = count(all.subtract(mPowers[x]), x);
        ++mCounts[x];
        total = total.add(2 * x + 1 == mCounts.length ? value : value.multiply2());
      }
      return total;
    }
  }

  private static final class DenseWords {
    private final int[][] mNeighbors;
    private final int[] mCounts;
    private final int[] mPowers;
    private final Z[] mMemo;
    private final int mFull;

    private DenseWords(final int[] counts, final int[][] neighbors, final int slots) {
      mCounts = counts;
      mNeighbors = neighbors;
      mMemo = new Z[slots];
      mPowers = new int[counts.length];
      int p = 1;
      for (int i = 0; i < counts.length; ++i) {
        mPowers[i] = p;
        p *= counts[i] + 1;
      }
      mFull = p - 1;
    }

    private Z count(final int unused, final int reflected, final int last) {
      if (unused == 0) {
        return Z.ONE;
      }
      final int reverse = mCounts.length - 1 - last;
      final int key = unused < reflected ? unused * mCounts.length + last
        : reflected < unused ? reflected * mCounts.length + reverse : unused * mCounts.length + Math.min(last, reverse);
      if (mMemo[key] != null) {
        return mMemo[key];
      }
      Z total = Z.ZERO;
      for (final int x : mNeighbors[last]) {
        if (mCounts[x] != 0) {
          --mCounts[x];
          total = total.add(count(unused - mPowers[x], reflected - mPowers[mCounts.length - 1 - x], x));
          ++mCounts[x];
        }
      }
      mMemo[key] = total;
      return total;
    }

    private Z count() {
      Z total = Z.ZERO;
      for (int x = 0; x < (mCounts.length + 1) / 2; ++x) {
        --mCounts[x];
        final Z value = count(mFull - mPowers[x], mFull - mPowers[mCounts.length - 1 - x], x);
        ++mCounts[x];
        total = total.add(2 * x + 1 == mCounts.length ? value : value.multiply2());
      }
      return total;
    }
  }

  // Letters adjacent to every other letter are interchangeable in the
  // step test. Refine their merged occurrences by a multinomial factor.
  private static Z dense(final int letters, final int copies, final int step) {
    final int universal = Math.max(0, step - (letters - step - 2));
    final int n = universal > 1 ? letters - universal + 1 : letters;
    final int center = universal > 1 ? n / 2 : -1;
    final int[] counts = new int[n];
    Arrays.fill(counts, copies);
    if (center >= 0) {
      counts[center] = Math.multiplyExact(universal, copies);
    }
    long slots = n;
    for (final int c : counts) {
      slots *= (long) c + 1;
      if (slots > 20000000) {
        return null;
      }
    }
    final int[][] neighbors = new int[n][];
    for (int i = 0; i < n; ++i) {
      final int[] possible = new int[n];
      final int left = center >= 0 && i > center ? i + universal - 1 : i;
      int k = 0;
      for (int j = 0; j < n; ++j) {
        final int right = center >= 0 && j > center ? j + universal - 1 : j;
        if (i == center || j == center || Math.abs(left - right) <= step) {
          possible[k++] = j;
        }
      }
      neighbors[i] = Arrays.copyOf(possible, k);
    }
    final Z result = new DenseWords(counts, neighbors, (int) slots).count();
    return center < 0 ? result : result.multiply(Functions.FACTORIAL.z(counts[center])
      .divide(Functions.FACTORIAL.z(copies).pow(universal)));
  }

  private static Z oneForbiddenPair(final int letters, final int copies) {
    final int separators = Math.multiplyExact(letters - 2, copies);
    final int gaps = separators + 1;
    final Z[] compositions = new Z[copies + 1];
    for (int k = 1; k <= copies; ++k) {
      compositions[k] = Functions.BINOMIAL.z(copies - 1, k - 1);
    }
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (int left = 1; left <= copies; ++left) {
      choose = choose.multiply(gaps - left + 1).divide(left);
      final int available = gaps - left;
      Z other = Z.ONE;
      Z rightTotal = Z.ZERO;
      for (int right = 1; right <= Math.min(copies, available); ++right) {
        other = other.multiply(available - right + 1).divide(right);
        rightTotal = rightTotal.add(other.multiply(compositions[right]));
      }
      total = total.add(choose.multiply(compositions[left]).multiply(rightTotal));
    }
    return total.multiply(Functions.FACTORIAL.z(separators).divide(Functions.FACTORIAL.z(copies).pow(letters - 2)));
  }

  private static Z fourLetterBridge(final int letters, final int m) {
    final int separators = Math.multiplyExact(letters - 4, m);
    final int q = separators + 1;
    final Z[][] choose = new Z[q + 2 * m + 1][m + 1];
    for (int n = 0; n < choose.length; ++n) {
      choose[n][0] = Z.ONE;
      for (int k = 1; k <= Math.min(n, m); ++k) {
        choose[n][k] = n == k ? Z.ONE : choose[n - 1][k - 1].add(choose[n - 1][k]);
      }
    }
    // Let a,b,c,d mark the letters of the reflexive path. A word's
    // numerator is (1-ac)(1-bd)-ad; its denominator is
    // (1-a-b)(1-c-d)-bc(1-a)(1-d). Each separator gives one more gap.
    // Expand the q-th power using the indicated two-term decompositions.
    Z result = Z.ZERO;
    for (int ac = 0; ac <= m; ++ac) {
      for (int bd = 0; bd <= ac; ++bd) {
        Z pair = Z.ZERO;
        for (int ad = 0; ad <= m - ac && ac + ad <= q; ++ad) {
          final int a = m - ac - ad;
          final int d = m - bd - ad;
          Z sum = Z.ZERO;
          for (int bc = 0; bc <= m - ac; ++bc) {
            final int b = m - bd - bc;
            final int c = m - ac - bc;
            final Z left = choose[q + bc + b - 1][b].multiply(choose[q + b + a - 1][a]);
            final Z right = choose[q + bc + c - 1][c].multiply(choose[q + c + d - 1][d]);
            sum = sum.add(choose[q + bc - 1][bc].multiply(left).multiply(right));
          }
          final Z term = choose[q][ad].multiply(choose[q - ad][ac]).multiply(choose[q - ad][bd]).multiply(sum);
          pair = ((ac + bd + ad) & 1) == 0 ? pair.add(term) : pair.subtract(term);
        }
        result = result.add(ac == bd ? pair : pair.multiply2());
      }
    }
    return result.multiply(Functions.FACTORIAL.z(separators).divide(Functions.FACTORIAL.z(m).pow(letters - 4)));
  }

  /**
   * Count the words, allowing adjacent equal letters.
   * @param letters size of the contiguous alphabet
   * @param copies number of copies of each letter
   * @param step largest allowed absolute adjacent difference
   * @return exact count
   */
  public static Z count(final int letters, final int copies, final int step) {
    if (letters < 0 || copies < 0 || step < 0) {
      throw new IllegalArgumentException();
    }
    if (letters <= 1 || copies == 0) {
      return Z.ONE;
    }
    if (step == 0) {
      return Z.ZERO;
    }
    if (step >= letters - 1) {
      return Functions.FACTORIAL.z(Math.multiplyExact(letters, copies)).divide(Functions.FACTORIAL.z(copies).pow(letters));
    }
    if (step == 1) {
      return onLine(letters, copies);
    }
    if (step == letters - 2) {
      // Only the two extreme letters cannot touch. The other letters
      // separate gaps, each filled with at most one extreme letter.
      return oneForbiddenPair(letters, copies);
    }
    if (step == letters - 3) {
      return fourLetterBridge(letters, copies);
    }
    if (copies == 1 && letters <= 20 && step >= 5) {
      final Subsets subsets = new Subsets(letters, step);
      final int all = (1 << letters) - 1;
      long total = 0;
      for (int first = 0; first < (letters + 1) / 2; ++first) {
        total += (2 * first + 1 == letters ? 1 : 2) * subsets.count(all ^ (1 << first), first);
      }
      return Z.valueOf(total);
    }
    if (copies > 1 && ((long) step + 1) * copies >= 9) {
      final Z value = dense(letters, copies, step);
      if (value != null) {
        return value;
      }
    }
    if (((long) step + 1) * copies <= 14) {
      return labelledPaths(letters, copies, step).divide(Functions.FACTORIAL.z(copies).pow(letters));
    }
    if (step == 2 && letters <= 7 && copies <= 20) {
      return BoundedWordRookTransfer.count(letters, copies, step);
    }
    final int universal = step - (letters - step - 2);
    if (universal > 0 && letters - universal == 6 && copies <= 14) {
      final int separators = Math.multiplyExact(universal, copies);
      return BoundedWordPower.count(6, copies, 2, separators + 1).multiply(Functions.FACTORIAL.z(separators)
        .divide(Functions.FACTORIAL.z(copies).pow(universal)));
    }
    return new Words(letters, copies, step).count();
  }
}
