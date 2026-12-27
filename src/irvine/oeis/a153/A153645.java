package irvine.oeis.a153;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A153645 Primes p such that p^2 + 4 and p^2 + 4p + 2 are also prime.
 * @author Gregory Morse
 */
public class A153645 extends FilterSequence {

  /** Construct the sequence. */
  public A153645() {
    super(1, new A000040(), n ->
      n.square().add(4).isProbablePrime() && n.square().add(n.multiply(4)).add(2).isProbablePrime());
  }
}
