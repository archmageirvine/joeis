package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A130053 G.f. A(x) = (1-x+x^2)/(1-x)^3 - x*[Sum_{n&gt;=0} x^(n + 2^n)]/(1-x)^2.
 * @author Gregory Morse
 */
public class A130053 extends Sequence0 {

  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z result = mA;
    mA = mA.add(mA.multiply(8).add(1).sqrt().subtract(1).divide2());
    return result;
  }
}
