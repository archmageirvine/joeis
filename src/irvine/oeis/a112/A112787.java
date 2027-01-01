package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A112787 Next term is the sum of previous term and the square of the sum of its decimal digits, with a(0) = 10.
 * @author Gregory Morse
 */
public class A112787 extends Sequence0 {

  private Z mA = Z.TEN;

  @Override
  public Z next() {
    final Z res = mA;
    mA = res.add(Functions.DIGIT_SUM.z(res).square());
    return res;
  }
}
