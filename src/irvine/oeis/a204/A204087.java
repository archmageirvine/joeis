package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A204087 Reduced Pascal triangle: C_R(n,m) = A003418(n) / max(A003418(m), A003418(n-m)), m=0,...,n.
 * @author Gregory Morse
 */
public class A204087 extends BaseTriangle {

  private final DirectSequence mLcm = DirectSequence.forceCreate(0, new A003418());
  /** Construct the sequence. */
  public A204087() {
    super(0, 0, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mLcm.a(n).divide(mLcm.a(Math.max(k, n - k)));
  }
}
