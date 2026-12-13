package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199908 Number of -7..7 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not equal modulo three (with -1 modulo 3 = 2).
 * @author Gregory Morse
 */
public class A199908 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199908() {
    super(7, Rule.DIFFERENT_RESIDUES);
  }
}
