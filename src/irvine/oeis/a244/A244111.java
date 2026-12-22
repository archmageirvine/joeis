package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A244111 Primes p such that p + phi(p) + mu(phi(p)) is also prime.
 * @author Gregory Morse
 */
public class A244111 extends FilterSequence {

  /** Construct the sequence. */
  public A244111() {
    super(1, new A000040(), n ->
      n.add(Functions.PHI.z(n)).add(Functions.MOBIUS.z(Functions.PHI.z(n))).isProbablePrime());
  }
}
