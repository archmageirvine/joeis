package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A180338 Triangle by rows, A033452 convolved with A000079.
 * @author Gregory Morse
 */
public class A180338 extends Triangle {
  @Override
  protected Z compute(final int n, final int k) {
    return Functions.BELL.z(k + 3).subtract(Functions.BELL.z(k + 2).multiply2()).shiftLeft(n - k);
  }
}
