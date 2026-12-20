package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a007.A007088;

/**
 * A339545 Primes p such that A007088(p) == A151799(p) (mod p).
 * @author Georg Fischer
 */
public class A339545 extends FilterSequence {

  private static final A007088 BINARY = new A007088();

  /** Construct the sequence. */
  public A339545() {
    super(1, new A000040().skip(1), p -> BINARY.a(p).mod(p).equals(Functions.PREV_PRIME.z(p)));
  }
}
