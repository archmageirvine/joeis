package irvine.oeis.a096;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a100.A100995;

/**
 * A096624 Numerators of the Riemann prime counting function.
 * @author Gregory Morse
 */
public class A096624 extends Sequence1 {

  private final A100995 mExponents = new A100995();
  private Q mSum = Q.ZERO;

  /** Select the numerator. */
  protected Z select(final Q sum) {
    return sum.num();
  }

  @Override
  public Z next() {
    final Z exponent = mExponents.next();
    if (!exponent.isZero()) {
      mSum = mSum.add(new Q(Z.ONE, exponent));
    }
    return select(mSum);
  }
}
