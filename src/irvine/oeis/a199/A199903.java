package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199903 Number of -2..2 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not equal modulo three (with -1 modulo 3 = 2).
 * @author Gregory Morse
 */
public class A199903 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199903() {
    super(2, Rule.DIFFERENT_RESIDUES);
  }
}
