package irvine.oeis.a305;

import irvine.oeis.recur.GreedyComplementaryRows;

/**
 * A305847 Solution a() of the complementary equation a(n) + b(n) = 5*n, where a(1) = 1. See Comments.
 * @author Gregory Morse
 */
public class A305847 extends GreedyComplementaryRows {
  /** Construct the sequence. */
  public A305847() {
    super(4, 0);
  }
}
