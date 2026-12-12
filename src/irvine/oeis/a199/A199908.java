package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199908
 * @author Gregory Morse
 */
public class A199908 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199908() {
    super(7, Rule.DIFFERENT_RESIDUES);
  }
}
