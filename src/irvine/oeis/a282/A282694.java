package irvine.oeis.a282;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a032.A032020;

/**
 * A282694 a(n) = (number of compositions of n into odd parts) - (number of compositions of n into distinct parts).
 * @author Gregory Morse
 */
public class A282694 extends A032020 {

  private int mN = -1;

  @Override
  public Z next() {
    return (++mN == 0 ? Z.ONE : Functions.FIBONACCI.z(mN)).subtract(super.next());
  }
}
