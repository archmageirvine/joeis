package irvine.oeis.triangle;

import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * Orbit counts for colorings of the triangular faces of a simplex.
 * @author Gregory Morse
 */
public final class SimplexFaceColoringCounts {
  private static final class Spectrum {
    private final Map<Long, Z> mEven = new HashMap<>();
    private final Map<Long, Z> mOdd = new HashMap<>();
    private final Z mOrder;

    private Spectrum(final int vertices) {
      mOrder = Functions.FACTORIAL.z(vertices);
      final IntegerPartition partitions = new IntegerPartition(vertices);
      final int[] cycleCounts = new int[vertices + 1];
      int[] p;
      while ((p = partitions.next()) != null) {
        IntegerPartition.toCountForm(p, cycleCounts);
        long period = 1;
        int cycles = 0;
        for (int l = 1; l < cycleCounts.length; ++l) {
          if (cycleCounts[l] > 0) {
            period = Functions.LCM.l(period, l);
            cycles += cycleCounts[l];
          }
        }
        final Map<Long, Z> map = ((vertices - cycles) & 1) == 0 ? mEven : mOdd;
        map.merge(inducedCycles(cycleCounts, period), mOrder.divide(PartitionUtils.per(cycleCounts)), Z::add);
      }
    }

    private static Z eval(final Map<Long, Z> map, final int k) {
      final Z colors = Z.valueOf(k);
      Z total = Z.ZERO;
      for (final Map.Entry<Long, Z> term : map.entrySet()) {
        total = total.add(colors.pow(term.getKey()).multiply(term.getValue()));
      }
      return total;
    }
  }

  private final int mMode;
  private final Map<Integer, Spectrum> mSpectra = new HashMap<>();
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (k <= 1) {
        return mMode == 2 ? Z.ZERO : Z.valueOf(k);
      }
      final Spectrum spectrum = mSpectra.computeIfAbsent(n + 1, Spectrum::new);
      final Z even = Spectrum.eval(spectrum.mEven, k);
      final Z odd = Spectrum.eval(spectrum.mOdd, k);
      final Z count;
      switch (mMode) {
        case 0:
          count = even.multiply2();
          break;
        case 1:
          count = even.add(odd);
          break;
        case 2:
          count = even.subtract(odd);
          break;
        default:
          count = odd.multiply2();
          break;
      }
      return count.divide(spectrum.mOrder);
    }
  };

  /**
   * Choose the symmetry statistic.
   * @param mode 0 for oriented, 1 for unoriented, 2 for chiral pairs, 3 for achiral
   */
  public SimplexFaceColoringCounts(final int mode) {
    mMode = mode;
  }

  private static Z fixedTriples(final int[] type, final long power) {
    final long[] counts = new long[4];
    for (int l = 1; l < type.length; ++l) {
      if (type[l] != 0) {
        final long g = Functions.GCD.l(l, power);
        final int length = (int) (l / g);
        if (length <= 3) {
          counts[length] += g * type[l];
        }
      }
    }
    // A fixed triple is a union of three singletons, a singleton and
    // a two-cycle, or one three-cycle.
    return Binomial.binomial(counts[1], 3).add(Z.valueOf(counts[1]).multiply(counts[2])).add(counts[3]);
  }

  private static long inducedCycles(final int[] type, final long period) {
    Z total = Z.ZERO;
    for (long d = 1; d <= period / d; ++d) {
      if (period % d == 0) {
        final long q = period / d;
        total = total.add(fixedTriples(type, d).multiply(Functions.PHI.l(q)));
        if (q != d) {
          total = total.add(fixedTriples(type, q).multiply(Functions.PHI.l(d)));
        }
      }
    }
    return total.divide(period).longValueExact();
  }

  /**
   * Count orbits for colorings from a palette.
   * @param n simplex dimension
   * @param k palette size
   * @return orbit count
   */
  public Z atMost(final int n, final int k) {
    return mCounts.get(n, k);
  }

  /**
   * Count orbits of surjective colorings.
   * @param n simplex dimension
   * @param k palette size
   * @return orbit count
   */
  public Z exactly(final int n, final int k) {
    return BinomialTransformTerms.weighted(k, -1, j -> atMost(n, Math.toIntExact(j)));
  }
}
