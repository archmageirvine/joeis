package irvine.oeis.a362;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A362605 Numbers whose prime factorization has more than one mode. Numbers without a unique exponent of maximum frequency in the prime signature.
 * @author Gregory Morse
 */
public class A362605 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A362605() {
    super(e -> e.length > 1 && e[0] == e[1]);
  }
}
