package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A267067 Primes p such that mu(p-2) = 1; that is, p-2 is squarefree and has an even number of prime factors, where mu is the Moebius function (A008683).
 * @author Gregory Morse
 */
public class A267067 extends FilterSequence {

  /** Construct the sequence. */
  public A267067() {
    super(1, new A000040(), n -> Functions.MOBIUS.z(n.subtract(2)).equals(Z.valueOf(1)));
  }
}
