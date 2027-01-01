package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A269633 Numbers whose arithmetic derivative is equal to their BCR, where BCR = A036044, binary-complement-and-reverse = take one's complement then reverse bit order.
 * @author Gregory Morse
 */
public class A269633 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    return d.equals(Z.valueOf(Long.reverse(~n) >>> Long.numberOfLeadingZeros(n)));
  }
}
