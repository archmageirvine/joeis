package irvine.oeis.a325;

import irvine.oeis.FilterSequence;

/**
 * A325161 Nonprime squarefree numbers not divisible by any two consecutive primes.
 * @author Gregory Morse
 */
public class A325161 extends FilterSequence {

  /** Construct the sequence. */
  public A325161() {
    super(1, new A325160(), n -> !n.isProbablePrime());
  }
}
