package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A328058 Primes p such that 2*p-1 is a semiprime.
 * @author Gregory Morse
 */
public class A328058 extends FilterSequence {

  /** Construct the sequence. */
  public A328058() {
    super(1, new A000040(), n -> Functions.BIG_OMEGA.z(n.multiply(2).subtract(1)).equals(Z.valueOf(2)));
  }
}
