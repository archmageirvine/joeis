package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199905 Number of -4..4 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not equal modulo three (with -1 modulo 3 = 2).
 * @author Gregory Morse
 */
public class A199905 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199905() {
    super(4, Rule.DIFFERENT_RESIDUES);
  }
}
