package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A331132 a(n) = Sum_{i=1..n} d(i)^2*d(i+1), where d(n) = A000005(n).
 * @author Gregory Morse
 */
public class A331132 extends Sequence1 {

  private Z mSum = Z.ZERO;
  private long mN = 1;
  private Z mD = Z.ONE;

  @Override
  public Z next() {
    final Z d = mD;
    mD = Functions.SIGMA0.z(++mN);
    mSum = mSum.add(d.square().multiply(mD));
    return mSum;
  }
}
