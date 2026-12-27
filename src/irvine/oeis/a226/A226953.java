package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A226953 Leap year numbers: numbers n such that tau(phi(n)) = phi(tau(n))^2, where tau(n) is the number of divisors of n and phi(n) the Euler totient function.
 * @author Gregory Morse
 */
public class A226953 extends FilterSequence {

  /** Construct the sequence. */
  public A226953() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, Functions.PHI.z(n)).equals(Functions.PHI.z(Functions.SIGMA.z(0, n)).square()));
  }
}
