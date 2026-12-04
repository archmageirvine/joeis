package irvine.oeis.a245;

import irvine.oeis.PrimeShiftPermutation;

/**
 * A245606 Permutation of natural numbers: a(1) = 1, a(2n) = 1 + A003961(a(n)), a(2n+1) = A003961(1+a(n)). [Where A003961(n) shifts the prime factorization of n one step left].
 * A003961(n) shifts the prime factorization of n one step left].
 * @author Gregory Morse
 */
public class A245606 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A245606() {
    super(true, true);
  }
}
