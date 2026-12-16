package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370589 Number of subsets of {1..n} containing n such that it is not possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370589 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370589() {
    super(Condition.IMPOSSIBLE, 1, true);
  }
}
