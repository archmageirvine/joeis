package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.FiniteExponentialKernels;

/**
 * A334162 a(0) = 1; thereafter a(n) = exp(-1/n) * Sum_{k&gt;=0} (n*k + 1)^n / (n^k * k!).
 * @author Gregory Morse
 */
public class A334162 extends Sequence0 {

  private final FiniteExponentialKernels mKernels = new FiniteExponentialKernels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mKernels.shiftedMoment(mN, mN, 1);
  }
}
