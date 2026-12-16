package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370640 Number of maximal subsets of {1..n} such that it is possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370640 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370640() {
    super(Condition.MAXIMAL, 1, false);
  }
}
