package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370639 Number of subsets of {1..n} containing n such that it is possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370639 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370639() {
    super(Condition.POSSIBLE, 1, true);
  }
}
