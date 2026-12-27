package irvine.oeis.a213;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A213079 Primes p such that 2p^2-1, 3p^2-2 and 4p^2-3 are also prime.
 * @author Gregory Morse
 */
public class A213079 extends FilterSequence {

  /** Construct the sequence. */
  public A213079() {
    super(1, new A000040(), n ->
      n.square().multiply(2).subtract(1).isProbablePrime() && n.square().multiply(3)
        .subtract(2).isProbablePrime() && n.square().multiply(4).subtract(3).isProbablePrime());
  }
}
