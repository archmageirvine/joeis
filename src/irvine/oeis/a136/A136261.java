package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a122.A122188;

/**
 * A136261 Triangle T(n,k) = k*A122188(n,k), read by rows.
 * @author Gregory Morse
 */
public class A136261 extends Sequence1 {

  private final Sequence mTriangle = new A122188().skip();
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mN) {
      ++mN;
      mK = 0;
      mTriangle.next(); // Skip the constant coefficient.
    }
    return mTriangle.next().multiply(++mK);
  }
}
