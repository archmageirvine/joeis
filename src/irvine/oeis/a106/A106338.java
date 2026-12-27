package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A106338 Triangle T, read by rows, equal to the matrix inverse of the triangle defined by [T^-1](n,k) = A075263(n,k)/n!, for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A106338 extends Sequence0 {

  private final A106340 mInverse = new A106340();
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    final Z t = mInverse.next().multiply(Functions.FACTORIAL.z(mK));
    return (mN & 1) == 0 ? t : t.negate();
  }
}
