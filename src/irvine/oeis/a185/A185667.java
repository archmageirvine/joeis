package irvine.oeis.a185;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000081;

/**
 * A185667 Primes in A000081. Primes which are number of rooted trees with n nodes for some n.
 * @author Georg Fischer
 */
public class A185667 extends FilterSequence {

  /** Construct the sequence. */
  public A185667() {
    super(1, new A000081(), t -> t.bigIntegerValue().isProbablePrime(80));
  }
}
