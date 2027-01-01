package irvine.oeis.a089;

import irvine.oeis.FilterSequence;

/**
 * A089152 Primes p such that 6*p-7 and 6*p-5 are twin primes and p is also a twin prime.
 * @author Gregory Morse
 */
public class A089152 extends FilterSequence {

  /** Construct the sequence. */
  public A089152() {
    super(1, new A089151(), p -> p.subtract(2).isProbablePrime() || p.add(2).isProbablePrime());
  }
}
