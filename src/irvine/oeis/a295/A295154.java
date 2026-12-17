package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295154 Numbers that have exactly six representations as a sum of five nonnegative squares.
 * @author Georg Fischer
 */
public class A295154 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295154() {
    super(5, 6);
  }
}
