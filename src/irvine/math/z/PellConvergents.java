package irvine.math.z;

import irvine.math.function.Functions;

/**
 * Continued fraction of a nonsquare root and norms of its convergents.
 * @author Gregory Morse
 */
public final class PellConvergents {

  private final long mD;
  private final long mRoot;
  private long mP;
  private long mQ = 1;
  private boolean mNegative;

  /**
   * Construct the continued fraction.
   * @param d positive nonsquare radicand
   */
  public PellConvergents(final long d) {
    mD = d;
    mRoot = Functions.SQRT.l(d);
    if (mRoot * mRoot == d) {
      throw new IllegalArgumentException();
    }
  }

  /**
   * Advance to the next convergent.
   * @return the partial quotient just used
   */
  public long step() {
    final long a = (mRoot + mP) / mQ;
    mP = a * mQ - mP;
    mQ = (mD - mP * mP) / mQ;
    mNegative = !mNegative;
    return a;
  }

  /**
   * Return the signed norm of the current convergent.
   * @return x^2 - d y^2 for the convergent x/y
   */
  public long norm() {
    return mNegative ? -mQ : mQ;
  }

  /**
   * Test whether a convergent attains a given norm.
   * @param d positive nonsquare radicand
   * @param target desired norm
   * @return true if attained
   */
  public static boolean hasNorm(final long d, final long target) {
    final PellConvergents cf = new PellConvergents(d);
    do {
      cf.step();
      if (cf.norm() == target) {
        return true;
      }
    } while (cf.norm() != 1);
    return false;
  }
}
