package irvine.oeis.a358;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A358591 Number of 2n-node rooted trees whose height, number of leaves, and number of internal (non-leaf) nodes are all equal.
 * are all equal.
 * @author Gregory Morse
 */
public class A358591 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A358591() {
    super(1, "x / (2 * (x + 2)) * (2 * x + 3 + (2 * x ^ 2 + 16 * x - 3) / (1 - 4 * x) ^ (3 / 2))");
  }
}
