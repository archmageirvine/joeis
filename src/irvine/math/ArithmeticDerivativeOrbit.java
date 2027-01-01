package irvine.math;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Iterate the arithmetic derivative until zero or a certified obstruction.
 * No bound on the number of iterations is assumed.
 * @author Gregory Morse
 */
public final class ArithmeticDerivativeOrbit {

  private long mSteps;
  private Z mMaximum = Z.ZERO;
  private Z mFirst = Z.ZERO;
  private boolean mZero;

  /**
   * Trace a nonnegative integer. A positive multiple of p^p remains
   * a positive multiple of p^p by the product rule, since (p^p)' = p^p.
   * @param start starting value
   */
  public ArithmeticDerivativeOrbit(final Z start) {
    Z n = start;
    while (!n.isZero()) {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (p.compareTo(fs.getExponent(p)) <= 0) {
          return;
        }
      }
      mMaximum = mMaximum.max(n);
      final Z next = fs.arithmeticDerivative();
      if (next.isOne() || (n.isOne() && mFirst.isZero())) {
        mFirst = n;
      }
      ++mSteps;
      n = next;
    }
    mZero = true;
  }

  /** @return whether the orbit reaches zero */
  public boolean reachesZero() {
    return mZero;
  }

  /** @return steps to zero, or minus the steps to an obstruction */
  public long signedSteps() {
    return mZero ? mSteps : -mSteps;
  }

  /** @return first noncomposite, or zero if none is reached */
  public Z firstNoncomposite() {
    return mFirst;
  }

  /** @return maximum on a path to zero, or zero otherwise */
  public Z maximum() {
    return mZero ? mMaximum : Z.ZERO;
  }
}
