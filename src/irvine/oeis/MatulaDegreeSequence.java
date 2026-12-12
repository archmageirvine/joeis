package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Matula-Goebel numbers of rooted trees with restrictions on positive outdegrees.
 * @author Gregory Morse
 */
public class MatulaDegreeSequence extends FilterNumberSequence {

  /** Restrictions on the nonleaf vertices. */
  public enum Restriction {
    /** All positive outdegrees odd. */
    ODD,
    /** All positive outdegrees equal. */
    UNIFORM,
    /** All positive outdegrees distinct. */
    DISTINCT
  }

  private static final class Validator {
    private final Restriction mRule;
    private final Map<Long, Long> mProfiles = new HashMap<>();

    private Validator(final Restriction rule) {
      mRule = rule;
      mProfiles.put(1L, 0L);
    }

    private long compute(final long n) {
      final FactorSequence fs = Jaguar.factor(n);
      long profile = 0;
      int degree = 0;
      for (final Z p : fs.toZArray()) {
        final int exponent = fs.getExponent(p);
        final long child = profile(Functions.PRIME_PI.l(p.longValueExact()));
        if (child < 0 || (mRule == Restriction.DISTINCT && child != 0 && (exponent != 1 || (profile & child) != 0))) {
          return -1;
        }
        profile |= child;
        degree += exponent;
      }
      // A positive signed long has at most 62 prime factors with multiplicity.
      final long root = 1L << degree;
      switch (mRule) {
        case ODD:
          return (degree & 1) == 0 ? -1 : profile | root;
        case UNIFORM:
          return (profile & ~root) == 0 ? root : -1;
        default:
          return (profile & root) == 0 ? profile | root : -1;
      }
    }

    private long profile(final long n) {
      final Long known = mProfiles.get(n);
      if (known != null) {
        return known;
      }
      final long profile = compute(n);
      mProfiles.put(n, profile);
      return profile;
    }
  }

  /**
   * Construct the sequence.
   * @param restriction condition on positive outdegrees
   */
  protected MatulaDegreeSequence(final Restriction restriction) {
    this(new Validator(restriction));
  }

  private MatulaDegreeSequence(final Validator v) {
    super(1, 1, n -> v.profile(n) >= 0);
  }
}
