package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A230918 Numbers k such that phi(k)^phi(k) == gcd(k, phi(k)) (mod k), where phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A230918 extends FilterSequence {

  /** Construct the sequence. */
  public A230918() {
    super(1, new A000027(), n -> {
      final Z phi = Functions.PHI.z(n);
      return n.isOne() || phi.modPow(phi, n).equals(n.gcd(phi));
    });
  }
}
