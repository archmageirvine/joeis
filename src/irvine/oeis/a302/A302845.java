package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a163.A163355;

/**
 * A302845 Permutation of nonnegative integers: a(n) = A163355(A064707(n)).
 * @author Gregory Morse
 */
public class A302845 extends A163355 {

  @Override
  public Z a(final Z n) {
    return super.a(Functions.GRAY_DECODE.z(Functions.GRAY_DECODE.z(n)));
  }
}
