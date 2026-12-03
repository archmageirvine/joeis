package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;

/**
 * A108504 Number of divisors of A025487(n) that are at most sqrt(A025487(n)).
 * @author Gregory Morse
 */
public class A108504 extends A025487 {

  @Override
  public Z next() {
    return Functions.SIGMA0.z(super.next()).add(1).divide2();
  }
}
