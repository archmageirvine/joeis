package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329972 Y-coordinate of a point moving in a triangular spiral.
 * @author Gregory Morse
 */
public class A329972 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final long s = Functions.SQRT.l(++mN);
    final long d = mN - s * s;
    return Z.valueOf(((s & 1) == 0 ? 0 : Math.min(d, 2 * s - d)) - s / 2);
  }
}
