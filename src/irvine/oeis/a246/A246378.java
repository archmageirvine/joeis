package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246378 Permutation of natural numbers: a(1) = 1, a(2n) = nthcomposite(a(n)), a(2n+1) = nthprime(a(n)), where nthcomposite = A002808, nthprime = A000040.
 * nthcomposite = A002808, nthprime = A000040.
 * @author Gregory Morse
 */
public class A246378 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246378() {
    super(1, Alphabet.SWAPPED_PARITY, Alphabet.PRIME);
  }
}
