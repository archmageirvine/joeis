package irvine.oeis.a245;

import irvine.oeis.PrimeShiftPermutation;

/**
 * A245605 Permutation of natural numbers: a(1) = 1, a(2n) = 2 * a(A064989(2n-1)), a(2n-1) = 1 + (2 * a(A064989(2n-1)-1)).
 * a(A064989(2n-1)-1)).
 * @author Gregory Morse
 */
public class A245605 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A245605() {
    super(false, true);
  }
}
