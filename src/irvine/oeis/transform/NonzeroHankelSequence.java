package irvine.oeis.transform;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Lexicographically first sequences whose contiguous Hankel determinants are nonzero.
 * @author Gregory Morse
 */
public class NonzeroHankelSequence extends Sequence1 {
  /** Restrictions on the generated sequence. */
  public enum Mode {
    /** Positive terms. */
    ANY,
    /** Distinct positive terms. */
    DISTINCT,
    /** Strictly increasing positive terms. */
    INCREASING,
    /** Nondecreasing positive terms. */
    NONDECREASING
  }

  private final Mode mMode;
  private final Set<Z> mUsed = new HashSet<>();
  private Z[] mOlder = {Z.ONE};
  private Z[] mPrevious = {Z.ONE};
  private int mN;
  private Z mLast = Z.ZERO;
  private Z mLeastUnused = Z.ONE;

  /**
   * Construct the sequence.
   * @param mode allowable terms
   */
  protected NonzeroHankelSequence(final Mode mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    final int max = (++mN + 1) / 2;
    final Z[] constants = new Z[max + 1];
    final Set<Z> forbidden = new HashSet<>();
    constants[1] = Z.ZERO;
    for (int n = 2; n <= max; ++n) {
      final Z coeff = mOlder[n - 1];
      // Condense adjacent Hankel minors, regarding the new last entry as a variable.
      final Z b = coeff.multiply(constants[n - 1]).subtract(mPrevious[n - 1].square()).divide(mOlder[n - 2]);
      constants[n] = b;
      final Z[] root = b.negate().divideAndRemainder(coeff);
      if (root[1].isZero() && root[0].signum() > 0) {
        forbidden.add(root[0]);
      }
    }
    Z term;
    switch (mMode) {
      case NONDECREASING:
        term = mLast.max(Z.ONE);
        break;
      case INCREASING:
        term = mLast.add(1);
        break;
      case DISTINCT:
        term = mLeastUnused;
        break;
      default:
        term = Z.ONE;
        break;
    }
    while (forbidden.contains(term) || mUsed.contains(term)) {
      term = term.add(1);
    }
    if (mMode == Mode.DISTINCT) {
      mUsed.add(term);
      while (mUsed.contains(mLeastUnused)) {
        mLeastUnused = mLeastUnused.add(1);
      }
    }
    final Z[] determinants = new Z[max + 1];
    determinants[0] = Z.ONE;
    determinants[1] = term;
    for (int n = 2; n <= max; ++n) {
      determinants[n] = mOlder[n - 1].multiply(term).add(constants[n]);
    }
    mOlder = mPrevious;
    mPrevious = determinants;
    mLast = term;
    return term;
  }
}
