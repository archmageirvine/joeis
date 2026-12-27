package irvine.oeis.a099;

import irvine.oeis.a100.A100021;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A099389 Subsequence of primes in sequence b(n) = 3*prime(n) - prime(n+1) - 3 (A100021).
 * @author Gregory Morse
 */
public class A099389 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A099389() {
    super(new A100021());
  }
}
