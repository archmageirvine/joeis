package irvine.oeis.a059;

import irvine.math.z.Z;

/**
 * A059495 For odd p such that 2^p-1 is a prime (A000043), write 2^p-1 = x^2+3*y^2; sequence gives values of y.
 * @author Gregory Morse
 */
public class A059495 extends A059494 {

  @Override
  protected Z select(final Z p, final Z x) {
    return p.subtract(x.square()).divide(3).sqrt();
  }
}
