package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A108618 A quaternion-generated sequence calculated using the rules given in the comment box with initial seed x = .5'i + .5'j + .5'k + .5e; version: "tes".
 * @author Gregory Morse
 */
public class A108618 extends Sequence0 {

  private Z mA = Z.ONE;
  private Z mB = Z.ONE;

  protected Z select(final Z a, final Z b) {
    return a;
  }

  @Override
  public Z next() {
    // By symmetry 2y = a + b(i+j+k). Twice the fractional part
    // of u/2 is the signed remainder of u on division by 2.
    final Z res = select(mA, mB);
    final Z u = mA.subtract(mB.multiply(3)).divide2();
    final Z v = mA.add(mB).divide2();
    mA = u.add(1 + (u.isOdd() ? u.signum() : 0) + (v.isOdd() ? 3 * v.signum() : 0));
    mB = v.add(1);
    return res;
  }
}
