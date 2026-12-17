package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295751 Numbers that have exactly ten representations as a sum of seven nonnegative squares.
 * @author Georg Fischer
 */
public class A295751 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295751() {
    super(7, 10);
  }
}
