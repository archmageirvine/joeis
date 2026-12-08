package irvine.oeis.a394;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A394406 Number of ordered rooted trees with non-root node weights summing to n such that the root has weight 0, non-root nodes have positive integer weights, and only non-root nodes of odd weight can have branches.
 * non-root nodes have positive integer weights, and only non-root nodes of odd weight can have branches.
 * @author Gregory Morse
 */
public class A394406 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A394406() {
    super(0, "(1 - 2 * x ^ 2 - (1 - x ^ 2) * sqrt((1 - x ^ 2 / (1 - x ^ 2)) ^ 2 - 4 * x / (1 - x ^ 2))) / (2 "
      + "* x)");
  }
}
