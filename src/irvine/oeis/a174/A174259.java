package irvine.oeis.a174;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A174259 Primes p such that (p^2+3*p-3) and (p^3+3*p^2-3) are also prime.
 * @author Gregory Morse
 */
public class A174259 extends FilterSequence {

  /** Construct the sequence. */
  public A174259() {
    super(1, new A000040(), n ->
      n.square().add(n.multiply(3)).subtract(3).isProbablePrime() && n.pow(3).add(n.square().multiply(3))
        .subtract(3).isProbablePrime());
  }
}
