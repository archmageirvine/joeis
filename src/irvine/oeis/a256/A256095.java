package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A256095 Triangle of greatest common divisors of two triangular numbers (A000217).
 * @author Gregory Morse
 */
public class A256095 extends Triangle {

  /** Construct the sequence. */
  public A256095() {
    super(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Functions.TRIANGULAR.z(n).gcd(Functions.TRIANGULAR.z(k));
  }
}
