package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A235773 Number of compositions of n into distinct powers of 3 and doubled powers of 3.
 * @author Gregory Morse
 */
public class A235773 extends Sequence0 {

  private long mN = -1;

  private Z count(final long n, final int length) {
    if (n == 0) {
      return Functions.FACTORIAL.z(length);
    }
    // At this ternary place choose neither, one, or both available parts.
    if (n % 3 == 0) {
      return count(n / 3, length).add(count(n / 3 - 1, length + 2));
    }
    return count(n / 3, length + 1);
  }

  @Override
  public Z next() {
    return count(++mN, 0);
  }
}
