package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A173334 Numbers k such that tau(phi(k)) = phi(sum-of-prime-divisors(k)).
 * @author Gregory Morse
 */
public class A173334 extends FilterSequence {

  /** Construct the sequence. */
  public A173334() {
    super(1, new A000027(), n -> !n.isOne() && Functions.SIGMA0.z(Functions.PHI.z(n)).equals(Functions.PHI.z(Functions.SOPF.z(n))));
  }
}
