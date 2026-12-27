package irvine.oeis.a153;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A153120 Primes p such that p^2 +- 42 are also primes.
 * @author Gregory Morse
 */
public class A153120 extends FilterSequence {

  /** Construct the sequence. */
  public A153120() {
    super(1, new A000040(), n ->
      n.square().subtract(42).abs().isProbablePrime() && n.square().add(42).isProbablePrime());
  }
}
