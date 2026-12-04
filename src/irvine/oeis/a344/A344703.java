package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A344703 Numbers k for which sigma(k^2) and psi(k^2) share a factor, where sigma is the sum of divisors, A000203, and psi is the Dedekind psi function, A001615.
 * and psi is the Dedekind psi function, A001615.
 * @author Gregory Morse
 */
public class A344703 extends FilterSequence {

  /** Construct the sequence. */
  public A344703() {
    super(1, new A000027(), n -> !Functions.SIGMA1.z(n.square()).gcd(Functions.DEDEKIND_PSI.z(n.square())).isOne());
  }
}
