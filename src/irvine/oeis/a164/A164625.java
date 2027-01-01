package irvine.oeis.a164;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A164625 Primes p such that p+floor(p/2)+floor(p/3)+floor(p/5) is also prime.
 * @author Gregory Morse
 */
public class A164625 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A164625() {
    super(1, p -> p.add(p.divide2()).add(p.divide(3)).add(p.divide(5)).isProbablePrime());
  }
}
