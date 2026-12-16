package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370638 Number of subsets of {1..n} such that a unique set can be obtained by choosing a different binary index of each element.
 * @author Gregory Morse
 */
public class A370638 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370638() {
    super(Condition.UNIQUE, 1, false);
  }
}
