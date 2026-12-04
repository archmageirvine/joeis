package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246206 Permutation of natural numbers: a(1) = 1, if A117966(n) &lt; 0, a(n) = A014580(a(-(A117966(n)))), otherwise a(n) = A091242(a(A117966(n)-1)).
 * otherwise a(n) = A091242(a(A117966(n)-1)).
 * @author Gregory Morse
 */
public class A246206 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246206() {
    super(1, Alphabet.TERNARY, Alphabet.POLYNOMIAL);
  }
}
