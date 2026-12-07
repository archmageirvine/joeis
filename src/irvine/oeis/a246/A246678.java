package irvine.oeis.a246;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A246678 Permutation of natural numbers: a(1) = 1, a(2n+1) = 1 + 2*a(n), a(2n) = A242378(A001511(n), (1+A000265(n))) - 1.
 * (1+A000265(n))) - 1.
 * @author Gregory Morse
 */
public class A246678 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246678() {
    super(PrimeShiftPermutations::shiftOnEven);
  }
}
