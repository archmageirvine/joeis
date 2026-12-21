package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A326416 The numbers k for which gcd(k, phi(k)) + gcd(k, tau(k)) = gcd(k, sigma(k)).
 * @author Gregory Morse
 */
public class A326416 extends FilterSequence {

  /** Construct the sequence. */
  public A326416() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(n, Functions.PHI.z(n)).add(Functions.GCD.z(n, Functions.SIGMA.z(0,
        n))).equals(Functions.GCD.z(n, Functions.SIGMA.z(1, n))));
  }
}
