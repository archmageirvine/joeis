package irvine.oeis.a188;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A188677 Primes p such that the minimum value of |p-2^x|, x&gt;0, is also a prime.
 * @author Gregory Morse
 */
public class A188677 extends FilterSequence {

  /** Construct the sequence. */
  public A188677() {
    super(1, new A000040(), A188677::isNearPowerPrime);
  }

  private static boolean isNearPowerPrime(final Z p) {
    final Z lower = Z.ONE.shiftLeft(p.bitLength() - 1);
    return p.subtract(lower).min(lower.multiply2().subtract(p)).isProbablePrime();
  }
}
