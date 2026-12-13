package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199904 Number of -3..3 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not equal modulo three (with -1 modulo 3 = 2).
 * @author Gregory Morse
 */
public class A199904 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199904() {
    super(3, Rule.DIFFERENT_RESIDUES);
  }
}
