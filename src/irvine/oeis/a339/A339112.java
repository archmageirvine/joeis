package irvine.oeis.a339;

import irvine.oeis.a106.A106349;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;

/**
 * A339112 Products of primes of semiprime index (A106349).
 * @author Gregory Morse
 */
public class A339112 extends PrimeMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A339112() {
    super(1, new A106349());
  }
}
