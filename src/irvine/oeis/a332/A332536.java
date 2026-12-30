package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a002.A002206;

/**
 * A332536 Numerators of coefficients in a series for the first Stieltjes constant gamma_1.
 * @author Gregory Morse
 */
public class A332536 extends AbstractSequence {

  private final Series<Q> mG = new A002206().s();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   */
  protected A332536(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A332536() {
    this(2);
  }

  protected Q nextCoefficient() {
    // The series of Blagouchine and Coppo starts with 3/2 - Pi^2/6.
    if (++mN == 0) {
      return new Q(3, 2);
    }
    if (mN == 1) {
      return new Q(-1, 6);
    }
    final Q h = Functions.HARMONIC.q(mN);
    Q sum = mG.coeff(mN).abs().divide((long) mN * mN);
    for (int k = 1; k < mN; ++k) {
      final int j = mN + 1 - k;
      sum = sum.add(mG.coeff(k).multiply(mG.coeff(j)).abs().multiply(h.subtract(Functions.HARMONIC.q(k))).divide(j));
    }
    return sum;
  }

  @Override
  public Z next() {
    return nextCoefficient().num();
  }
}
