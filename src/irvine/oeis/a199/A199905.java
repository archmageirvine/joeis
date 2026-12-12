package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199905
 * @author Gregory Morse
 */
public class A199905 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199905() {
    super(4, Rule.DIFFERENT_RESIDUES);
  }
}
