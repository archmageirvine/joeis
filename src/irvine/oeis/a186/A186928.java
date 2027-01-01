package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.a006.A006899;
import irvine.oeis.a096.A096067;

/**
 * A186928 Greater of two consecutive 3-smooth numbers having no common divisors.
 * @author Gregory Morse
 */
public class A186928 extends A006899 {

  private final A096067 mGap = new A096067();

  /** Construct the sequence. */
  public A186928() {
    super.next();
  }

  @Override
  public Z next() {
    // Coprime neighbors must be pure powers, except for the initial 1.
    while (!mGap.next().isZero()) {
      super.next();
    }
    return super.next();
  }
}
