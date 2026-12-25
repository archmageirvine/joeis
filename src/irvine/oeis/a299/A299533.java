package irvine.oeis.a299;

import irvine.oeis.recur.GreedyComplementaryRows;

/**
 * A299533 Solution (b(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299533 extends GreedyComplementaryRows {
  /** Construct the sequence. */
  public A299533() {
    super(3, 1);
  }
}
