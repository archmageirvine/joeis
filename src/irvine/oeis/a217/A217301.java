package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A217301 Numbers n such that gcd(n, phi(n)) = gcd(phi(n), sigma(n)) = gcd(sigma(n), n) = tau(n).
 * @author Gregory Morse
 */
public class A217301 extends FilterSequence {

  /** Construct the sequence. */
  public A217301() {
    super(1, new A000027(), k -> {
      final Z phi = Functions.PHI.z(k);
      final Z sigma = Functions.SIGMA1.z(k);
      final Z g = k.gcd(phi);
      return g.equals(Functions.SIGMA0.z(k)) && g.equals(phi.gcd(sigma)) && g.equals(k.gcd(sigma));
    });
  }
}
