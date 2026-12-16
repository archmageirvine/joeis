package irvine.oeis.a370;

import irvine.oeis.BinaryIndexSubsets;

/**
 * A370636 Number of subsets of {1..n} such that it is possible to choose a different binary index of each element.
 * @author Gregory Morse
 */
public class A370636 extends BinaryIndexSubsets {

  /** Construct the sequence. */
  public A370636() {
    super(Condition.POSSIBLE, 1, false);
  }
}
