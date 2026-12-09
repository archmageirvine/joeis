package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.LongConsumer;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;

/**
 * Counts modular digit arrays by grouping their exact column character sums.
 * @author Gregory Morse
 */
public class SpectralModularLineArray extends ExchangeableModularLineArray {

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
  private final Map<Integer, Spectrum> mForward = new HashMap<>();
  private final Map<Integer, Spectrum> mTranspose = new HashMap<>();
  private final Map<Integer, Double> mForwardCost = new HashMap<>();
  private final Map<Integer, Double> mReverseCost = new HashMap<>();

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
  public SpectralModularLineArray(final int offset, final int row, final int col, final int alphabet, final int base,
                                 final int rowMod, final int rowResidue, final boolean rowEqual,
                                 final int colMod, final int colResidue, final boolean colEqual) {
    super(offset, row, col, alphabet, base, rowMod, rowResidue, rowEqual, colMod, colResidue, colEqual);
    mAlphabet = alphabet;
    mBase = base;
    mRows = new Rule(rowMod, rowResidue, rowEqual);
    mColumns = new Rule(colMod, colResidue, colEqual);
  }

  private static Z[] zeros(final int size) {
    final Z[] a = new Z[size];
    Arrays.fill(a, Z.ZERO);
    return a;
  }

  private static Z[] one(final int size) {
    final Z[] a = zeros(size);
    a[0] = Z.ONE;
    return a;
  }

  private static Z[] multiply(final Z[] a, final Z[] b) {
    final int m = a.length;
    final Z[] product = zeros(m);
    for (int i = 0; i < m; ++i) {
      if (!a[i].isZero()) {
        for (int j = 0; j < m; ++j) {
          if (!b[j].isZero()) {
            final int k = (i + j) % m;
            product[k] = product[k].add(a[i].multiply(b[j]));
          }
        }
      }
    }
    return product;
  }

  private static Z[] normalize(final Z[] p) {
    // At every primitive root other than 1, the sum of all m powers is 0.
    final Z last = p[p.length - 1];
    if (!last.isZero()) {
      for (int i = 0; i < p.length; ++i) {
        p[i] = p[i].subtract(last);
      }
    }
    return p;
  }

  private static final class Mode {
    private final Z[] mCycle;
    private final Z[][] mWeights;
    private final boolean mScalar;
    private Z[] mPower;

    private Mode(final Z[] cycle, final Z[][] weights) {
      mCycle = cycle;
      mWeights = weights;
      mScalar = Arrays.stream(cycle, 1, cycle.length).allMatch(Z::isZero);
      mPower = one(cycle.length);
    }

    private Z contribution(final int phase) {
      if (mScalar) {
        if (phase == 0) {
          mPower[0] = mPower[0].multiply(mCycle[0]);
        }
        return mPower[0].multiply(mWeights[phase][0]);
      }
      if (phase == 0) {
        mPower = normalize(multiply(mPower, mCycle));
      }
      Z total = Z.ZERO;
      for (int j = 0; j < mPower.length; ++j) {
        if (!mWeights[phase][j].isZero()) {
          total = total.add(mPower[j].multiply(mWeights[phase][j]));
        }
      }
      return total;
    }
  }

  private final class Frequencies {
    private final int[] mWeights;
    private final int[] mEnds;
    private final int mStart;
    private final ModularFrequencyOrbits mUnitOrbits;
    private final int[] mCombinedUnits;
    private final double mOrbits;

    private Frequencies(final int width, final Rule rowRule, final Rule colRule) {
      final int c = colRule.mModulus;
      final Map<Integer, Integer> weights = new TreeMap<>();
      for (int j = 0, power = 1 % rowRule.mModulus; j < width; ++j) {
        weights.merge(power, 1, Integer::sum);
        power = (int) ((long) power * mBase % rowRule.mModulus);
      }
      mWeights = new int[width];
      mEnds = new int[width];
      int start = 0;
      if (rowRule.mEqual && rowRule.mModulus % c == 0 && rowRule.mTarget % c == 0) {
        // Adding a multiple of the row weight vector does not change
        // any row polynomial. Fix one frequency in a largest group.
        int group = 0;
        int largest = 0;
        for (final Map.Entry<Integer, Integer> e : weights.entrySet()) {
          if (e.getValue() > largest) {
            group = e.getKey();
            largest = e.getValue();
          }
        }
        mWeights[0] = group;
        mEnds[0] = 1;
        weights.put(group, largest - 1);
        start = 1;
      }
      mStart = start;
      double sortedOrbits = 1;
      for (final Map.Entry<Integer, Integer> e : weights.entrySet()) {
        final int count = e.getValue();
        final int end = start + count;
        Arrays.fill(mWeights, start, end, e.getKey());
        Arrays.fill(mEnds, start, end, end);
        sortedOrbits *= Binomial.binomial((long) c + count - 1, count).doubleValue();
        start = end;
      }
      final ModularFrequencyOrbits unitOrbits = new ModularFrequencyOrbits(c);
      final double normalizedOrbits = unitOrbits.count(width - mStart);
      final double separate = Math.min(sortedOrbits, normalizedOrbits);
      final int[] units = c <= 32 ? smallUnits(c) : null;
      final double combined = units == null ? Double.POSITIVE_INFINITY : combinedCount(c, units);
      mCombinedUnits = combined < separate ? units : null;
      mUnitOrbits = mCombinedUnits == null && normalizedOrbits < sortedOrbits ? unitOrbits : null;
      mOrbits = mCombinedUnits == null ? separate : combined;
    }

    private int[] smallUnits(final int c) {
      final int[] units = new int[c];
      int used = 0;
      for (int a = 1; a < c; ++a) {
        if (Functions.GCD.i(a, c) == 1) {
          units[used++] = a;
        }
      }
      return Arrays.copyOf(units, used);
    }

    private long combinedCount(final int c, final int[] units) {
      long total = 0;
      for (final int a : units) {
        // A fixed multiset must have constant multiplicity on each
        // cycle of the residue permutation x -> a*x.
        final long[] counts = new long[mWeights.length + 1];
        counts[0] = 1;
        final boolean[] seen = new boolean[c];
        for (int f = 0; f < c; ++f) {
          if (!seen[f]) {
            int next = f;
            int length = 0;
            do {
              seen[next] = true;
              ++length;
              next = a * next % c;
            } while (next != f);
            for (int j = length; j < counts.length; ++j) {
              counts[j] += counts[j - length];
            }
          }
        }
        long fixed = 1;
        for (int left = mStart; left < mEnds.length; left = mEnds[left]) {
          fixed *= counts[mEnds[left] - left];
        }
        total += fixed;
      }
      return total / units.length;
    }
  }

  private final class RowWords {
    private final Rule mRule;
    private final long[][] mSuffix;
    private final long[] mTotals;

    private RowWords(final int[] weights, final Rule rule) {
      mRule = rule;
      mSuffix = new long[weights.length + 1][rule.mModulus];
      mTotals = new long[weights.length + 1];
      mSuffix[weights.length][0] = 1;
      mTotals[weights.length] = 1;
      for (int pos = weights.length - 1; pos >= 0; --pos) {
        final long[] remaining = mSuffix[pos + 1];
        final long[] current = mSuffix[pos];
        for (int r = 0; r < rule.mModulus; ++r) {
          if (remaining[r] == 0) {
            continue;
          }
          for (int d = 0; d < mAlphabet; ++d) {
            current[(int) ((r + (long) weights[pos] * d) % rule.mModulus)] += remaining[r];
          }
        }
        mTotals[pos] = mAlphabet * mTotals[pos + 1];
      }
    }

    private long completions(final int used, final int residue) {
      final int wanted = Math.floorMod(mRule.mTarget - residue, mRule.mModulus);
      final long equal = mSuffix[used][wanted];
      return mRule.mEqual ? equal : mTotals[used] - equal;
    }
  }

  private final class Spectrum extends MemorySequence {
    private final Rule mRowRule;
    private final Rule mColRule;
    private final int mModulus;
    private final Frequencies mQuotient;
    private final RowWords mRowWords;
    private final List<int[]> mScales = new ArrayList<>();
    private final Z mDivisor;
    private final List<Mode> mModes = new ArrayList<>();
    private int mPhase = 0;

    private Spectrum(final int width, final Rule rowRule, final Rule colRule) {
      super(1);
      mRowRule = rowRule;
      mColRule = colRule;
      mModulus = colRule.mModulus;
      mQuotient = new Frequencies(width, rowRule, colRule);
      mRowWords = new RowWords(mQuotient.mWeights, rowRule);
      mDivisor = Z.valueOf(mModulus).pow(width).multiply(Functions.PHI.l(mModulus));
      int scale = 1;
      do {
        final int[] permutation = new int[mModulus];
        for (int j = 0; j < mModulus; ++j) {
          permutation[j] = scale * j % mModulus;
        }
        mScales.add(permutation);
        scale = scale * mBase % mModulus;
      } while (scale != 1);
      final FrequencyCollector data = new FrequencyCollector(width);
      data.rows(0, 0);
      if (mQuotient.mUnitOrbits == null) {
        final long units = mQuotient.mCombinedUnits == null ? 0 : (1L << mQuotient.mCombinedUnits.length) - 1L;
        data.frequencies(mQuotient.mStart, mQuotient.mStart, 0, units);
      } else {
        // A unit scaling permutes the primitive roots. Include its
        // exact orbit weight in the Ramanujan trace, not extra states.
        mQuotient.mUnitOrbits.enumerate(data.mFrequency, mQuotient.mStart, data::addProfile);
      }
      makeModes(data.mProfiles);
    }

    private final class FrequencyCollector {
      private final List<int[]> mRowsFound = new ArrayList<>();
      private final int[] mDigits;
      private final int[] mFrequency;
      private final int[] mScaled;
      private final int[] mFactorials;
      private final Map<String, long[]> mProfiles = new HashMap<>();

      private FrequencyCollector(final int width) {
        mDigits = new int[width];
        mFrequency = new int[width];
        mScaled = new int[width];
        mFactorials = new int[width + 1];
        mFactorials[0] = 1;
        for (int j = 1; j <= width; ++j) {
          mFactorials[j] = j * mFactorials[j - 1];
        }
      }

      private void rows(final int position, final int residue) {
        if (mRowWords.completions(position, residue) == 0) {
          return;
        }
        if (position == mDigits.length) {
          mRowsFound.add(mDigits.clone());
          return;
        }
        for (int d = 0; d < mAlphabet; ++d) {
          mDigits[position] = d;
          rows(position + 1, (int) ((residue + (long) mQuotient.mWeights[position] * d) % mRowRule.mModulus));
        }
      }

      private void frequencies(final int position, final int start, final int low, final long units) {
        if (position == mFrequency.length) {
          final long scalars = units == 0 ? 1 : mQuotient.mCombinedUnits.length / Long.bitCount(units);
          addProfile(orbitSize() * scalars);
          return;
        }
        for (int t = low; t < mModulus; ++t) {
          mFrequency[position] = t;
          final int next = position + 1;
          if (next == mQuotient.mEnds[position]) {
            final long stabilizer = units == 0 ? 0 : compareBlock(start, next, units);
            if (stabilizer >= 0) {
              frequencies(next, next, 0, stabilizer);
            }
          } else {
            frequencies(next, start, t, units);
          }
        }
      }

      private long compareBlock(final int start, final int end, final long units) {
        long tied = units;
        for (long remaining = units; remaining != 0; remaining &= remaining - 1) {
          final int index = Long.numberOfTrailingZeros(remaining);
          final int a = mQuotient.mCombinedUnits[index];
          if (a == 1) {
            continue;
          }
          for (int j = start; j < end; ++j) {
            mScaled[j] = a * mFrequency[j] % mModulus;
          }
          Arrays.sort(mScaled, start, end);
          for (int j = start; j < end; ++j) {
            if (mScaled[j] != mFrequency[j]) {
              if (mScaled[j] < mFrequency[j]) {
                return -1;
              }
              tied &= ~(1L << index);
              break;
            }
          }
        }
        return tied;
      }

      private long orbitSize() {
        long multiplier = 1;
        for (int left = mQuotient.mStart; left < mFrequency.length; left = mQuotient.mEnds[left]) {
          final int end = mQuotient.mEnds[left];
          int multiplicity = mFactorials[end - left];
          for (int start = left; start < end;) {
            final int f = mFrequency[start];
            int j = start + 1;
            while (j < end && mFrequency[j] == f) {
              ++j;
            }
            final int copies = j - start;
            multiplicity /= mFactorials[copies];
            start = j;
          }
          multiplier *= multiplicity;
        }
        return multiplier;
      }

      private void addProfile(final long orbit) {
        final char[] profile = new char[mModulus];
        for (final int[] digits : mRowsFound) {
          int exponent = 0;
          for (int j = 0; j < digits.length; ++j) {
            exponent += mFrequency[j] * digits[j];
          }
          ++profile[exponent % mModulus];
        }
        final long[] phases = mProfiles.computeIfAbsent(new String(profile), p -> new long[mModulus]);
        final int shifts = mQuotient.mStart == 1 ? mModulus : 1;
        for (int d = 0; d < shifts; ++d) {
          int phase = 0;
          long multiplier = orbit;
          for (int j = 0; j < mFrequency.length; ++j) {
            final int t = (mFrequency[j] + d * (mQuotient.mWeights[j] % mModulus)) % mModulus;
            phase += t;
            if (!mColRule.mEqual) {
              multiplier *= t == 0 ? mModulus - 1 : -1;
            }
          }
          phases[Math.floorMod(-phase * mColRule.mTarget, mModulus)] += multiplier;
        }
      }
    }

    private long[] trace() {
      final long[] trace = new long[mModulus];
      for (int d = 1; d <= mModulus; ++d) {
        if (mModulus % d == 0) {
          final long contribution = d * Functions.MOBIUS.l(mModulus / d);
          for (int j = 0; j < mModulus; j += d) {
            trace[j] += contribution;
          }
        }
      }
      return trace;
    }

    private void makeModes(final Map<String, long[]> profiles) {
      final long[] trace = trace();
      final Map<List<Z>, Z[][]> modes = new HashMap<>();
      final int period = mScales.size();
      for (final Map.Entry<String, long[]> entry : profiles.entrySet()) {
        final long[] weights = new long[mModulus];
        for (int e = 0; e < mModulus; ++e) {
          for (int s = 0; s < mModulus; ++s) {
            weights[e] += trace[(s + e) % mModulus] * entry.getValue()[s];
          }
        }
        if (Arrays.stream(weights).allMatch(w -> w == 0)) {
          continue;
        }
        final Z[][] prefix = new Z[period][];
        Z[] cycle = one(mModulus);
        for (int phase = 0; phase < period; ++phase) {
          prefix[phase] = cycle;
          final Z[] row = zeros(mModulus);
          for (int j = 0; j < mModulus; ++j) {
            row[mScales.get(phase)[j]] = Z.valueOf(entry.getKey().charAt(j));
          }
          cycle = multiply(cycle, row);
        }
        final Z[][] combined = modes.computeIfAbsent(Arrays.asList(normalize(cycle)), key -> {
          final Z[][] a = new Z[period][];
          for (int i = 0; i < period; ++i) {
            a[i] = zeros(mModulus);
          }
          return a;
        });
        for (int r = 0; r < period; ++r) {
          for (int j = 0; j < mModulus; ++j) {
            Z value = combined[r][j];
            for (int e = 0; e < mModulus; ++e) {
              final long w = weights[(j + e) % mModulus];
              if (w != 0 && !prefix[r][e].isZero()) {
                value = value.add(prefix[r][e].multiply(w));
              }
            }
            combined[r][j] = value;
          }
        }
      }
      for (final Map.Entry<List<Z>, Z[][]> mode : modes.entrySet()) {
        mModes.add(new Mode(mode.getKey().toArray(new Z[0]), mode.getValue()));
      }
    }

    @Override
    protected Z computeNext() {
      if (++mPhase == mScales.size()) {
        mPhase = 0;
      }
      Z trace = Z.ZERO;
      for (final Mode mode : mModes) {
        trace = trace.add(mode.contribution(mPhase));
      }
      final Z[] division = trace.divideAndRemainder(mDivisor);
      if (!division[1].isZero() || division[0].signum() < 0) {
        throw new ArithmeticException("Invalid modular array character sum");
      }
      return division[0];
    }
  }

  private double cost(final int width, final Rule rowRule, final Rule colRule) {
    if (width < 4 || width > 9 || colRule.mModulus < 2 || Functions.GCD.i(mBase, colRule.mModulus) != 1
      || mAlphabet > 36 || rowRule.mModulus > 4096) {
      return Double.POSITIVE_INFINITY;
    }
    final Frequencies plan = new Frequencies(width, rowRule, colRule);
    final double frequencies = plan.mOrbits;
    final long rows = new RowWords(plan.mWeights, rowRule).completions(0, 0);
    // These estimates only select between the exact algorithms.
    final double work = frequencies * Math.max(1, rows);
    return work <= 40000000 && frequencies <= 250000 && rows <= 4096 ? work : Double.POSITIVE_INFINITY;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n < 1 || k < 1) {
      return super.matrixElement(n, k);
    }
    // At small heights, keep the direct transfer when at least one of
    // its two residue arrays is cheap. Height alone cannot bound the
    // memory of a dense residue profile for a large modulus.
    final double dense = Math.min(k * Math.log(mColumns.mModulus) + Math.log(mRows.mModulus),
      n * Math.log(mRows.mModulus) + Math.log(mColumns.mModulus));
    final boolean expensiveDense = dense > Math.log(262144);
    final double forward = n < 8 && !expensiveDense ? Double.POSITIVE_INFINITY
      : mForwardCost.computeIfAbsent(k, w -> cost(w, mRows, mColumns));
    final double reverse = k < 8 && !expensiveDense ? Double.POSITIVE_INFINITY
      : mReverseCost.computeIfAbsent(n, w -> cost(w, mColumns, mRows));
    if (!Double.isFinite(Math.min(forward, reverse))) {
      return super.matrixElement(n, k);
    }
    return forward <= reverse
      ? mForward.computeIfAbsent(k, w -> new Spectrum(w, mRows, mColumns)).a(n)
      : mTranspose.computeIfAbsent(n, w -> new Spectrum(w, mColumns, mRows)).a(k);
  }

  static final class ModularFrequencyOrbits {
    private static final class Factor {
      private final int mPrime;
      private final int mSize;
      private final long mIdempotent;

      private Factor(final int prime, final int power, final int modulus) {
        mPrime = prime;
        mSize = power;
        final int other = modulus / power;
        mIdempotent = (long) other * Z.valueOf(other % power).modInverse(Z.valueOf(power)).intValueExact();
      }

      private double count(final int width) {
        double count = 1;
        for (int d = mPrime; ; d *= mPrime) {
          count += (Math.pow(d, width) - Math.pow(d / mPrime, width)) / (d - d / mPrime);
          if (d == mSize) {
            return count;
          }
        }
      }
    }

    private final int mModulus;
    private final List<Factor> mFactors = new ArrayList<>();

    ModularFrequencyOrbits(final int modulus) {
      mModulus = modulus;
      int remaining = modulus;
      for (int p = 2; p <= remaining / p; ++p) {
        if (remaining % p == 0) {
          int power = 1;
          do {
            remaining /= p;
            power *= p;
          } while (remaining % p == 0);
          mFactors.add(new Factor(p, power, modulus));
        }
      }
      if (remaining > 1) {
        mFactors.add(new Factor(remaining, remaining, modulus));
      }
    }

    double count(final int width) {
      double count = 1;
      for (final Factor factor : mFactors) {
        count *= factor.count(width);
      }
      return count;
    }

    void enumerate(final int[] vector, final int start, final LongConsumer accept) {
      new Enumeration(vector, start, accept).component(0, 1);
    }

    private final class Enumeration {
      private final int[] mVector;
      private final int mStart;
      private final LongConsumer mAccept;

      private Enumeration(final int[] vector, final int start, final LongConsumer accept) {
        mVector = vector;
        mStart = start;
        mAccept = accept;
      }

      private void component(final int index, final long weight) {
        if (index == mFactors.size()) {
          mAccept.accept(weight);
          return;
        }
        final Factor f = mFactors.get(index);
        // Include the zero vector in this component once.
        component(index + 1, weight);
        for (int d = f.mPrime; ; d *= f.mPrime) {
          final long size = d - d / f.mPrime;
          new Orbit(index + 1, f.mPrime, d, f.mIdempotent * (f.mSize / d), weight * size).pick(mStart, false);
          if (d == f.mSize) {
            break;
          }
        }
      }

      private final class Orbit {
        private final int mNext;
        private final int mPrime;
        private final int mOrder;
        private final long mStep;
        private final long mWeight;

        private Orbit(final int next, final int prime, final int order, final long step, final long weight) {
          mNext = next;
          mPrime = prime;
          mOrder = order;
          mStep = step % mModulus;
          mWeight = weight;
        }

        private void digit(final int position, final int digit, final boolean primitive) {
          final int was = mVector[position];
          mVector[position] = (int) ((was + mStep * digit) % mModulus);
          pick(position + 1, primitive);
          mVector[position] = was;
        }

        private void pick(final int position, final boolean primitive) {
          if (position == mVector.length) {
            if (primitive) {
              component(mNext, mWeight);
            }
            return;
          }
          if (primitive) {
            for (int d = 0; d < mOrder; ++d) {
              digit(position, d, true);
            }
          } else {
            // The first unit coordinate of a primitive vector is 1.
            for (int d = 0; d < mOrder; d += mPrime) {
              digit(position, d, false);
            }
            digit(position, 1, true);
          }
        }
      }
    }
  }
}
