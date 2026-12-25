package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * Orbit counts for face colorings under signed coordinate permutations.
 * @author Gregory Morse
 */
public final class SignedFaceColorings {
  private static final class Spectrum {
    private final Map<Long, Z> mPositive = new HashMap<>();
    private final Map<Long, Z> mNegative = new HashMap<>();
    private final Z mGroupOrder;

    private Spectrum(final int n) {
      mGroupOrder = Functions.FACTORIAL.z(n).shiftLeft(n);
    }

    private static Z evaluate(final Map<Long, Z> counts, final Z colors) {
      Z total = Z.ZERO;
      for (final Map.Entry<Long, Z> term : counts.entrySet()) {
        total = total.add(colors.pow(term.getKey()).multiply(term.getValue()));
      }
      return total;
    }
  }

  private final int mShape;
  private final int mMode;
  private final Map<Integer, Spectrum> mSpectra = new HashMap<>();
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k == 0) {
        return Z.ZERO;
      }
      if (k == 1 || fixedAxes(n, mShape) > n) {
        return mMode == 2 ? Z.ZERO : Z.valueOf(k);
      }
      if (mShape == 4) {
        final long pairs = (long) k * (k - 1) / 2;
        // Full orbits are multisets of unordered opposite-facet color pairs.
        // They are chiral exactly when the pairs are nonmonochromatic and distinct.
        final Z all = Binomial.binomial(pairs + k + n - 1, n);
        final Z chiral = Binomial.binomial(pairs, n);
        return select(all.add(chiral), all, chiral);
      }
      final Spectrum spectrum = mSpectra.computeIfAbsent(n, q -> {
        final Spectrum s = new Spectrum(q);
        signedTypes(q, 0, 0, new int[q], fixedAxes(q, mShape), s);
        return s;
      });
      final Z pos = Spectrum.evaluate(spectrum.mPositive, Z.valueOf(k));
      final Z neg = Spectrum.evaluate(spectrum.mNegative, Z.valueOf(k));
      return select(pos.multiply2().divide(spectrum.mGroupOrder),
        pos.add(neg).divide(spectrum.mGroupOrder), pos.subtract(neg).divide(spectrum.mGroupOrder));
    }
  };

  /**
   * Choose the face action and the required symmetry statistic.
   * @param shape face action selector
   * @param mode 0 for oriented, 1 for unoriented, 2 for chiral pairs, 3 for achiral
   */
  public SignedFaceColorings(final int shape, final int mode) {
    mShape = shape;
    mMode = mode;
  }

  private Z select(final Z oriented, final Z unoriented, final Z chiral) {
    switch (mMode) {
      case 0:
        return oriented;
      case 1:
        return unoriented;
      case 2:
        return chiral;
      default:
        return unoriented.subtract(chiral);
    }
  }

  private static int fixedAxes(final int n, final int shape) {
    switch (shape) {
      case 0: // Cube edges: one free coordinate.
        return n - 1;
      case 1: // Cross-polytope edges: two signed coordinates.
        return 2;
      case 2: // Cube square faces: two free coordinates.
        return n - 2;
      case 3: // Cross-polytope triangular faces: three signed coordinates.
        return 3;
      case 4: // Cube facets: one signed coordinate.
        return 1;
      default: // Cross-polytope facets: all coordinates signed.
        return n;
    }
  }

  /**
   * Compute the width of an exact-coloring row.
   * @param n dimension
   * @param shape face action selector
   * @return number of faces
   */
  public static int faces(final int n, final int shape) {
    final int d = fixedAxes(n, shape);
    return d > n ? 1 : Binomial.binomial(n, d).shiftLeft(d).intValueExact();
  }

  private static Z fixedPoints(final long exponent, final int[] type, final int length, final int fixed) {
    final Z[] counts = new Z[fixed + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (int j = 0; j < length; ++j) {
      final int len = type[j] / 2 + 1;
      final int split = Math.toIntExact(Functions.GCD.l(len, exponent));
      if ((type[j] & 1) == 0 || ((exponent / split) & 1) == 0) {
        final int cycle = len / split;
        // A selected positive cycle has two consistent sign assignments.
        for (int c = 0; c < split; ++c) {
          for (int k = fixed; k >= cycle; --k) {
            counts[k] = counts[k].add(counts[k - cycle].multiply2());
          }
        }
      }
    }
    return counts[fixed];
  }

  private static long cycles(final int[] type, final int length, final int fixed, final long order) {
    Z total = Z.ZERO;
    // Average the fixed-point counts of all powers. Powers with the
    // same gcd with the order generate the same subgroup.
    for (long d = 1; d <= order / d; ++d) {
      if (order % d == 0) {
        final long q = order / d;
        total = total.add(fixedPoints(d, type, length, fixed).multiply(Functions.PHI.l(q)));
        if (d != q) {
          total = total.add(fixedPoints(q, type, length, fixed).multiply(Functions.PHI.l(d)));
        }
      }
    }
    return total.divide(order).longValueExact();
  }

  private static void signedTypes(final int remaining, final int lower, final int length, final int[] type,
                                  final int fixed, final Spectrum spectrum) {
    if (remaining > 0) {
      for (int t = lower; t < 2 * remaining; ++t) {
        type[length] = t;
        signedTypes(remaining - t / 2 - 1, t, length + 1, type, fixed, spectrum);
      }
      return;
    }
    long order = 1;
    int parity = 0;
    int repetition = 0;
    Z centralizer = Z.ONE;
    for (int j = 0; j < length; ++j) {
      final int len = type[j] / 2 + 1;
      final int negative = type[j] & 1;
      repetition = j > 0 && type[j] == type[j - 1] ? repetition + 1 : 1;
      centralizer = centralizer.multiply(2L * len * repetition);
      order = Functions.LCM.l(order, (long) len << negative);
      parity ^= (len - 1 + negative) & 1;
    }
    final Map<Long, Z> spectrumPart = parity == 0 ? spectrum.mPositive : spectrum.mNegative;
    spectrumPart.merge(cycles(type, length, fixed, order), spectrum.mGroupOrder.divide(centralizer), Z::add);
  }

  /**
   * Count colorings from a palette of the specified size.
   * @param n dimension
   * @param k palette size
   * @return orbit count
   */
  public Z atMost(final int n, final int k) {
    return mCounts.get(n, k);
  }

  /**
   * Count colorings that use every color of a palette.
   * @param n dimension
   * @param k palette size
   * @return orbit count
   */
  public Z exactly(final int n, final int k) {
    return BinomialTransformTerms.weighted(k, -1, j -> atMost(n, Math.toIntExact(j)));
  }
}
