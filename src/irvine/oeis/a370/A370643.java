package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370643 Number of subsets of {2..n} such that it is not possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370643 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370643() {
    super(Condition.IMPOSSIBLE, 2, false);
  }
}
