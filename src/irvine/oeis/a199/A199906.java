package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199906 Number of -5..5 arrays x(0..n-1) of n elements with zero sum, and adjacent elements not equal modulo three (with -1 modulo 3 = 2).
 * @author Gregory Morse
 */
public class A199906 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199906() {
    super(5, Rule.DIFFERENT_RESIDUES);
  }
}
