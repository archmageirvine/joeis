package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a007.A007953;

/**
 * A403018 a(n) = max_{i=0..n} S_10(i) + S_10(n-i) where S_10(x) = A007953(x) is the decimal digit sum of x.
 * @author Sean A. Irvine
 */
public class A403018 extends Sequence0 {

  private final Sequence mA = new A007953().skip();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    return Functions.DIGIT_LENGTH.z(mN + 1).subtract(1).multiply(9).add(mA.next()).subtract(1);
  }
}
