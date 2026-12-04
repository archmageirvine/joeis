package irvine.oeis.a246;

import irvine.oeis.PairedOrdinalPermutation;

/**
 * A246210 Permutation of nonnegative integers: a(0) = 0, a(1) = 1, and for n &gt; 1, if A117966(n) &lt; 1, a(n) = 1 + 2*a(-(A117966(n))), otherwise a(n) = 2*a(A117966(n)-1).
 * + 2*a(-(A117966(n))), otherwise a(n) = 2*a(A117966(n)-1).
 * @author Gregory Morse
 */
public class A246210 extends PairedOrdinalPermutation {

  /** Construct the sequence. */
  public A246210() {
    super(0, Alphabet.TERNARY, Alphabet.SWAPPED_PARITY);
  }
}
