package irvine.oeis.a199;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A199495 Number of permutations of [n] starting and ending with an odd number.
 * @author Gregory Morse
 */
public class A199495 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.valueOf(mN);
    }
    final long odd = (mN + 1) / 2;
    return Functions.FACTORIAL.z(mN - 2).multiply(odd).multiply(odd - 1);
  }
}
