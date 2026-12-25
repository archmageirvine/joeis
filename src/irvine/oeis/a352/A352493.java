package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.a230.A230595;
import irvine.oeis.a351.A351982;

/**
 * A352493 Number of non-constant integer partitions of n into prime parts with prime multiplicities.
 * @author Gregory Morse
 */
public class A352493 extends A351982 {
  private final A230595 mConstant = new A230595();
  private int mN = -1;

  @Override
  public Z next() {
    final Z count = super.next();
    return ++mN == 0 ? Z.ZERO : count.subtract(mConstant.next());
  }
}
