package irvine.oeis.a245;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A245701 Permutation of natural numbers: a(1) = 1, a(A014580(n)) = 2*a(n), a(A091242(n)) = 2*a(n)+1, where A014580(n) = binary code for n-th irreducible polynomial over GF(2), A091242(n) = binary code for n-th reducible polynomial over GF(2).
 * A014580(n) = binary code for n-th irreducible polynomial over GF(2), A091242(n) = binary code for n-th reducible
 * polynomial over GF(2).
 * @author Gregory Morse
 */
public class A245701 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A245701() {
    super(1, Alphabet.POLYNOMIAL, Alphabet.PARITY);
  }
}
