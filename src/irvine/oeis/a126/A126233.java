package irvine.oeis.a126;

import irvine.oeis.prime.LeastOddInterprimeMultiple;

/**
 * A126233 Smallest number k such that (prime(k+1)+prime(k))/2 is odd and divisible by n-th odd prime.
 * @author Gregory Morse
 */
public class A126233 extends LeastOddInterprimeMultiple {

  /** Construct the sequence. */
  public A126233() {
    super(true);
  }
}
