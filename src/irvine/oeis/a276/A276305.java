package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A276305 Primes p such that d(p*(2p+1)) = 12 where d(n) is the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A276305 extends FilterSequence {

  /** Construct the sequence. */
  public A276305() {
    super(1, new A000040(), n -> Functions.SIGMA.z(0, n.multiply(n.multiply(2).add(1))).equals(Z.valueOf(12)));
  }
}
