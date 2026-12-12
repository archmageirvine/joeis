package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199904
 * @author Gregory Morse
 */
public class A199904 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199904() {
    super(3, Rule.DIFFERENT_RESIDUES);
  }
}
