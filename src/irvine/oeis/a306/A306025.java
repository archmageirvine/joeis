package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.FiniteExponentialKernels;

/**
 * A306025 Number of length-n restricted growth strings (RGS) with growth &lt;= n and first element in [n].
 * @author Gregory Morse
 */
public class A306025 extends Sequence0 {

  private final FiniteExponentialKernels mKernels = new FiniteExponentialKernels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mKernels.moment(mN, mN);
  }
}
