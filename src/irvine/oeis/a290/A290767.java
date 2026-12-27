package irvine.oeis.a290;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A290767 Primes p such that p^2 +/- p +/- 1 are all nonprimes.
 * @author Gregory Morse
 */
public class A290767 extends FilterSequence {

  /** Construct the sequence. */
  public A290767() {
    super(1, new A000040(), n ->
      !(n.square().add(n).add(1).isProbablePrime() || n.square().add(n).subtract(1).isProbablePrime() || n
        .square().subtract(n).add(1).isProbablePrime() || n.square().subtract(n)
        .subtract(1).isProbablePrime()));
  }
}
