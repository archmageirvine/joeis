package irvine.oeis.a104;

import irvine.oeis.FilterSequence;

/**
 * A104216 Primes p such that the sum of the digits of the p-th lower twin prime is a lower twin prime.
 * @author Gregory Morse
 */
public class A104216 extends FilterSequence {

  /** Construct the sequence. */
  public A104216() {
    super(1, new A104215(), n -> n.isProbablePrime());
  }
}
