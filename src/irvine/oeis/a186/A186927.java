package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.a006.A006899;
import irvine.oeis.a096.A096067;

/**
 * A186927 Lesser of two consecutive 3-smooth numbers having no common divisors.
 * @author Gregory Morse
 */
public class A186927 extends A006899 {

  private final A096067 mGap = new A096067();

  @Override
  public Z next() {
    // Coprime neighbors must be pure powers, except for the initial 1.
    while (!mGap.next().isZero()) {
      super.next();
    }
    return super.next();
  }
}
