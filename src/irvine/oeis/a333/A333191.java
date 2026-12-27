package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A333191 Number of compositions of n whose run-lengths are either strictly increasing or strictly decreasing.
 * @author Gregory Morse
 */
public class A333191 extends Sequence0 {

  private final A333192 mIncreasing = new A333192();
  private int mN = -1;

  @Override
  public Z next() {
    final Z increasing = mIncreasing.next();
    return ++mN == 0 ? Z.ONE : increasing.shiftLeft(1).subtract(Functions.SIGMA0.z(mN));
  }
}
