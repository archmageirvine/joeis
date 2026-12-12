package irvine.oeis.a199;

import irvine.oeis.AdjacentZeroSumSequence;

/**
 * A199903
 * @author Gregory Morse
 */
public class A199903 extends AdjacentZeroSumSequence {

  /** Construct the sequence. */
  public A199903() {
    super(2, Rule.DIFFERENT_RESIDUES);
  }
}
