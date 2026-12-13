package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a163.A163355;

/**
 * A302843 Permutation of nonnegative integers: a(n) = A163355(A006068(n)).
 * @author Gregory Morse
 */
public class A302843 extends A163355 {

  @Override
  public Z a(final Z n) {
    return super.a(Functions.GRAY_DECODE.z(n));
  }
}
