package irvine.oeis.a120;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A120101 Triangle T(n,k) = lcm(1,...,2*n+2)/((k+1)*binomial(2*k+2,k+1)).
 * @author Gregory Morse
 */
public class A120101 extends BaseTriangle {

  private final DirectSequence mLcm = DirectSequence.forceCreate(0, new A003418());
  /** Construct the sequence. */
  public A120101() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mLcm.a(2L * n + 2).divide(Binomial.binomial(2L * k + 2, k + 1).multiply(k + 1L));
  }
}
