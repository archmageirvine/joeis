package irvine.oeis.a375;

import irvine.math.z.Z;

/**
 * A375188 Number of non-unitary square divisors of n!.
 * @author Gregory Morse
 */
public class A375188 extends A375187 {

  @Override
  protected Z result(final Z unitary, final Z total) {
    return total.subtract(unitary);
  }
}
