package irvine.oeis.a219;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A219602 Primes p such that p^2-2 is composite.
 * @author Gregory Morse
 */
public class A219602 extends FilterSequence {

  /** Construct the sequence. */
  public A219602() {
    super(1, new A000040(), p -> !p.square().subtract(2).isProbablePrime());
  }
}
