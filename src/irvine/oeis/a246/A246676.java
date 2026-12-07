package irvine.oeis.a246;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A246676 Permutation of natural numbers: a(n) = A242378(A007814(n), (1+A000265(n))) - 1.
 * @author Gregory Morse
 */
public class A246676 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A246676() {
    super(PrimeShiftPermutations::byValuation);
  }
}
