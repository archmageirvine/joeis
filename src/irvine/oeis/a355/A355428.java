package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.gf.FiniteExponentialKernels;

/**
 * A355428 a(n) = n! * [x^n] 1/(1 - Sum_{k=1..n} (exp(k*x) - 1)/k).
 * @author Gregory Morse
 */
public class A355428 extends Sequence0 {

  private final FiniteExponentialKernels mKernels = new FiniteExponentialKernels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mKernels.reciprocal(mN, mN);
  }
}
