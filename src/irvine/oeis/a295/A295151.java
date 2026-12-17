package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295151 Numbers that have exactly three representations as a sum of five nonnegative squares.
 * @author Georg Fischer
 */
public class A295151 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295151() {
    super(5, 3);
  }
}
