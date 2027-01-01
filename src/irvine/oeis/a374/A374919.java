package irvine.oeis.a374;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A374919 Primes p such that -(p - 1)^p == p (mod 2*p - 1).
 * @author Gregory Morse
 */
public class A374919 extends FilterSequence {

  /** Construct the sequence. */
  public A374919() {
    super(1, new A000040(), k -> k.subtract(1).modPow(k, k.multiply2().subtract(1)).equals(k.subtract(1)));
  }
}
