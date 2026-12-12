package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199906
 * @author Gregory Morse
 */
public class A199906 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199906() {
    super(5, Rule.DIFFERENT_RESIDUES);
  }
}
