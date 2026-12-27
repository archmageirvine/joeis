package irvine.oeis.a245;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A245641 Prime numbers P such that 8*P^2-1 and 24*P^3-1 are also primes.
 * @author Gregory Morse
 */
public class A245641 extends FilterSequence {

  /** Construct the sequence. */
  public A245641() {
    super(1, new A000040(), n ->
      n.square().multiply(8).subtract(1).isProbablePrime() && n.pow(3).multiply(24)
        .subtract(1).isProbablePrime());
  }
}
