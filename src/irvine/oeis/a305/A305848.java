package irvine.oeis.a305;

import irvine.oeis.recur.GreedyComplementaryRows;

/**
 * A305848 Solution b() of the complementary equation a(n) + b(n) = 5n, where a(1) = 1. See Comments.
 * @author Gregory Morse
 */
public class A305848 extends GreedyComplementaryRows {
  /** Construct the sequence. */
  public A305848() {
    super(4, 1);
  }
}
