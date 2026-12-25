package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;

/**
 * A318635 Let A be the series with A(0)=0 and A'(0)=1 satisfying A(A(x)) = sinh(arcsin(x)). Then a(n) = (2*n-1)! * [x^(2*n-1)] A(x) for n&gt;=1.
 * @author Gregory Morse
 */
public class A318635 extends CompositionEquation {

  private Z mTarget = Z.ONE;

  @Override
  protected Z determine(final int n) {
    // The EGF sinh(arcsin(x)) has c(n) = ((n-2)^2+1)*c(n-2).
    final long k = n - 2L;
    mTarget = mTarget.multiply(k * k + 1);
    return mTarget.subtract(coefficient(2, n)).divide2();
  }

  /** Construct the sequence. */
  public A318635() {
    super(1, 1, 2, 2, true, 1);
  }
}
