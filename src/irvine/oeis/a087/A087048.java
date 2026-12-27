package irvine.oeis.a087;

import irvine.math.group.RealQuadraticClassNumber;
import irvine.math.z.Z;
import irvine.oeis.a079.A079896;

/**
 * A087048 Class number of indefinite quadratic forms over the integers in two variables with discriminant D = D(n) = A079896(n), n&gt;=1.
 * @author Gregory Morse
 */
public class A087048 extends A079896 {

  @Override
  public Z next() {
    return Z.valueOf(RealQuadraticClassNumber.count(super.next().intValueExact(), true));
  }
}
