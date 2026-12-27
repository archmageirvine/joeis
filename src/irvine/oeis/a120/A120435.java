package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A120435 Triangle read by rows: T(n,k) = lcm(1,2,3,4,...,n)/k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A120435 extends BaseTriangle {

  private final DirectSequence mLcm = DirectSequence.forceCreate(0, new A003418());
  /** Construct the sequence. */
  public A120435() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return mLcm.a(n).divide(k);
  }
}
