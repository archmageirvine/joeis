package irvine.oeis.a394;

import irvine.oeis.a393.A393235;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A394411 Number of ordered rooted trees with node weights summing to n such that the root has weight 0, non-root nodes have positive integer weights, and no two adjacent sibling nodes have the same weight.
 * @author Gregory Morse
 */
public class A394411 extends RowSumSequence {

  /** Construct the sequence. */
  public A394411() {
    super(0, new A393235());
  }
}
