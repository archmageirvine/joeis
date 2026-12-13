package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199907 Number of -6..6 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not equal modulo three (with -1 modulo 3 = 2).
 * @author Gregory Morse
 */
public class A199907 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199907() {
    super(6, Rule.DIFFERENT_RESIDUES);
  }
}
