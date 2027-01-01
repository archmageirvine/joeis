package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A180057 The LCM of the n-th row of the triangle of Eulerian numbers, A008292.
 * @author Gregory Morse
 */
public class A180057 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z lcm = Z.ONE;
    for (int k = 0; k < mN; ++k) {
      lcm = lcm.lcm(Functions.EULERIAN1.z(mN, k));
    }
    return lcm;
  }
}
