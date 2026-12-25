package irvine.oeis.a299;

import irvine.oeis.recur.GreedyComplementaryRows;

/**
 * A299423 Solution (c(n)) of the system of 3 complementary equations in Comments.
 * @author Gregory Morse
 */
public class A299423 extends GreedyComplementaryRows {
  /** Construct the sequence. */
  public A299423() {
    super(3, 2);
  }
}
