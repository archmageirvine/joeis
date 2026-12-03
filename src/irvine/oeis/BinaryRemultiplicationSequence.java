package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;

/**
 * Count or find extremal inverse images of the two binary remultiplication maps.
 * @author Gregory Morse
 */
public class BinaryRemultiplicationSequence extends Sequence0 {

  /** Statistic of the preimages of one value. */
  protected enum Statistic {
    /** Number of preimages. */
    COUNT,
    /** Least preimage, or zero. */
    MINIMUM,
    /** Greatest preimage, or zero. */
    MAXIMUM
  }

  private static final class Preimages {
    private static final Preimages EMPTY = new Preimages(Z.ZERO, Z.ZERO, Z.ZERO);
    private final Z mCount;
    private final Z mMin;
    private final Z mMax;

    private Preimages(final Z count, final Z min, final Z max) {
      mCount = count;
      mMin = min;
      mMax = max;
    }

    private static Preimages single(final Z n) {
      return new Preimages(Z.ONE, n, n);
    }

    private Preimages add(final Preimages other) {
      return mCount.isZero() ? other : other.mCount.isZero() ? this
        : new Preimages(mCount.add(other.mCount), mMin.min(other.mMin), mMax.max(other.mMax));
    }

    private Preimages multiply(final Z p) {
      return new Preimages(mCount, mMin.multiply(p), mMax.multiply(p));
    }
  }

  private final Statistic mStatistic;
  private final Map<Z, Preimages> mPending;
  private Z mN = Z.NEG_ONE;

  /**
   * Construct the requested preimage statistic.
   * @param upward true for the map from polynomials to integers
   * @param statistic count, minimum, or maximum
   */
  protected BinaryRemultiplicationSequence(final boolean upward, final Statistic statistic) {
    mPending = upward ? new HashMap<>() : null;
    mStatistic = statistic;
  }

  private Preimages upward(final Z n) {
    // Carryless multiplication never exceeds ordinary multiplication.
    // Thus the output at n has no unexamined preimages larger than n.
    mPending.merge(BinaryPolynomialTransforms.ordinaryProduct(n), Preimages.single(n), Preimages::add);
    final Preimages found = mPending.remove(n);
    return found == null ? Preimages.EMPTY : found;
  }

  private static boolean contains(int larger, int smaller, final int[] radices) {
    for (final int radix : radices) {
      if (larger % radix < smaller % radix) {
        return false;
      }
      larger /= radix;
      smaller /= radix;
    }
    return true;
  }

  private static Z code(int index, final List<List<Z>> powers) {
    Z result = Z.ONE;
    for (final List<Z> base : powers) {
      final int exponent = index % base.size();
      if (exponent != 0) {
        result = BinaryPolynomial.multiply(result, base.get(exponent));
      }
      index /= base.size();
    }
    return result;
  }

  private static Preimages downward(final Z n) {
    if (n.compareTo(Z.ONE) <= 0) {
      return Preimages.single(n);
    }
    final Map<Z, Integer> factors = BinaryPolynomial.factor(n);
    final int[] radices = new int[factors.size()];
    final List<List<Z>> powers = new ArrayList<>();
    int size = 1;
    int k = 0;
    for (final Map.Entry<Z, Integer> f : factors.entrySet()) {
      final int radix = f.getValue() + 1;
      radices[k++] = radix;
      size = Math.multiplyExact(size, radix);
      final List<Z> base = new ArrayList<>(radix);
      base.add(Z.ONE);
      for (int j = 1; j < radix; ++j) {
        base.add(BinaryPolynomial.multiply(base.get(j - 1), f.getKey()));
      }
      powers.add(base);
    }
    // Divisors are the exponent vectors in this mixed-radix box.
    // An unbounded knapsack over prime-coded divisors counts each multiset once.
    final Preimages[] ways = new Preimages[size];
    ways[0] = Preimages.single(Z.ONE);
    for (int d = 1; d < size; ++d) {
      final Z prime = code(d, powers);
      if (Predicates.PRIME.is(prime)) {
        for (int i = d; i < size; ++i) {
          if (ways[i - d] != null && contains(i, d, radices)) {
            final Preimages additional = ways[i - d].multiply(prime);
            ways[i] = ways[i] == null ? additional : ways[i].add(additional);
          }
        }
      }
    }
    return ways[size - 1] == null ? Preimages.EMPTY : ways[size - 1];
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Preimages found = mPending == null ? downward(mN) : upward(mN);
    switch (mStatistic) {
      case MINIMUM:
        return found.mMin;
      case MAXIMUM:
        return found.mMax;
      default:
        return found.mCount;
    }
  }
}
