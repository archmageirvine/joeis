package irvine.oeis.a394;

import irvine.oeis.a395.A395304;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A394498 Number of ordered rooted trees with total edge weight n such that all groups of sibling edges have weights in standard order.
 * @author Gregory Morse
 */
public class A394498 extends RowSumSequence {

  /** Construct the sequence. */
  public A394498() {
    super(0, new A395304());
  }
}
