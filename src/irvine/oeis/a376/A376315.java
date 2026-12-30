package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376315 Positive numbers k such that 2*k^k is a cube.
 * @author Gregory Morse
 */
public class A376315 extends Sequence1 {

  // Comparing exponents modulo 3 gives 2*t^3 or 4*t^3 with t = 1 (mod 3).
  private Z mA = Z.ONE;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z a = mA.pow(3).multiply2();
    final Z b = mB.pow(3).multiply(4);
    if (a.compareTo(b) < 0) {
      mA = mA.add(3);
      return a;
    }
    mB = mB.add(3);
    return b;
  }
}
