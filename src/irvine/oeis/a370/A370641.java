package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370641 Number of maximal subsets of {1..n} containing n such that it is possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370641 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370641() {
    super(Condition.MAXIMAL, 1, true);
  }
}
