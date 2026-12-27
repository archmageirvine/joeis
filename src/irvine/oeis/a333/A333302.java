package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A333302 Numbers produced by iteratively sorting the digits of the last number from largest to smallest in base 10 and then doubling, starting with the number 1.
 * @author Gregory Morse
 */
public class A333302 extends Sequence1 {

  private Z mN = Z.ONE;

  @Override
  public Z next() {
    final Z value = mN;
    mN = Functions.DIGIT_SORT_DESCENDING.z(10, mN).multiply2();
    return value;
  }
}
