package irvine.oeis.a246;

import irvine.oeis.PrimeShiftPermutation;

/**
 * A246375 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A003961(1+a(n)). [Where A003961(n) shifts the prime factorization of n one step towards larger primes].
 * shifts the prime factorization of n one step towards larger primes].
 * @author Gregory Morse
 */
public class A246375 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246375() {
    super(true, false);
  }
}
