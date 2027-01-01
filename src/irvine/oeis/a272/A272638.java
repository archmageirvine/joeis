package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A272638 a(1)=1, a(2)=4; thereafter a(n) = squarefree part of a(n-1)+a(n-2).
 * @author Gregory Morse
 */
public class A272638 extends Sequence1 {

  private Z mA = Z.ONE;
  private Z mB = Z.FOUR;

  @Override
  public Z next() {
    final Z res = mA;
    mA = mB;
    mB = Functions.CORE.z(res.add(mA));
    return res;
  }
}
