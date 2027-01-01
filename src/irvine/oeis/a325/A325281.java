package irvine.oeis.a325;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A325281 Numbers of the form a*b, a*a*b, or a*a*b*c where a, b, and c are distinct primes. Numbers with sorted prime signature (1,1), (1,2), or (1,1,2).
 * @author Gregory Morse
 */
public class A325281 extends PrimeSignatureFilterSequence {

  /** Construct the sequence. */
  public A325281() {
    super(e -> e.length == 2 && e[0] <= 2 && e[1] == 1
      || e.length == 3 && e[0] == 2 && e[1] == 1 && e[2] == 1);
  }
}
