package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370637 Number of subsets of {1..n} such that it is not possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370637 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370637() {
    super(Condition.IMPOSSIBLE, 1, false);
  }
}
