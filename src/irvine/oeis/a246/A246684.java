package irvine.oeis.a246;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A246684 "Caves of prime shift" permutation: a(1) = 1, a(n) = A242378(A007814(n), 2*a(A003602(n))) - 1.
 * @author Gregory Morse
 */
public class A246684 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246684() {
    super(PrimeShiftPermutations::shiftCaves);
  }
}
