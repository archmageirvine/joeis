package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199907
 * @author Gregory Morse
 */
public class A199907 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199907() {
    super(6, Rule.DIFFERENT_RESIDUES);
  }
}
