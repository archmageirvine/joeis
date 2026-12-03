package irvine.oeis.a253;

import irvine.oeis.transform.PrimeShiftPermutation;
import irvine.oeis.transform.PrimeShiftPermutations;

/**
 * A253552 Permutation of natural numbers: a(n) = A252752(A005940(n+1)) - 1.
 * @author Gregory Morse
 */
public class A253552 extends PrimeShiftPermutation {

  /** Construct the sequence. */
  public A253552() {
    super(PrimeShiftPermutations::viaDoudna);
  }
}
