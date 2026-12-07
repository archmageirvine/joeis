package irvine.oeis.a398;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A398320 Number of digits in prime(n)^prime(n).
 * @author Sean A. Irvine
 */
public class A398320 extends A000040 {

  @Override
  public Z next() {
    final Z p = super.next();
    return Functions.DIGIT_LENGTH.z(p.pow(p));
  }
}
