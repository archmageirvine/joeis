package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295743 Numbers that have exactly three representations of a sum of seven nonnegative squares.
 * @author Georg Fischer
 */
public class A295743 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295743() {
    super(7, 3);
  }
}
