package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Matula-Goebel numbers of trees satisfying a thinning-limb condition.
 * @author Gregory Morse
 */
public class MatulaThinningSequence extends FilterNumberSequence {

  private static final class Validator {
    private final boolean mStrict;
    private final boolean mIdentity;
    private final Map<Long, Integer> mDegree = new HashMap<>();

    private Validator(final boolean strict, final boolean identity) {
      mStrict = strict;
      mIdentity = identity;
      mDegree.put(1L, 0);
    }

    private int compute(final long n) {
      final FactorSequence fs = Jaguar.factor(n);
      int degree = 0;
      int largestChild = -1;
      // The child types are prime indices; their multiplicities are the
      // prime exponents. An identity tree cannot repeat a child type.
      for (final Z p : fs.toZArray()) {
        final int exponent = fs.getExponent(p);
        if (mIdentity && exponent != 1) {
          return -1;
        }
        final int child = degree(Functions.PRIME_PI.l(p.longValueExact()));
        if (child < 0) {
          return -1;
        }
        degree += exponent;
        largestChild = Math.max(largestChild, child);
      }
      return largestChild <= degree - (mStrict ? 1 : 0) ? degree : -1;
    }

    private int degree(final long n) {
      final Integer known = mDegree.get(n);
      if (known != null) {
        return known;
      }
      final int degree = compute(n);
      mDegree.put(n, degree);
      return degree;
    }
  }

  /**
   * Select the Matula-Goebel numbers with the given condition.
   * @param strict forbid equality of parent and child outdegrees
   * @param identity require all rooted automorphisms to be trivial
   */
  protected MatulaThinningSequence(final boolean strict, final boolean identity) {
    this(new Validator(strict, identity));
  }

  private MatulaThinningSequence(final Validator v) {
    super(1, 1, n -> v.degree(n) >= 0);
  }
}
