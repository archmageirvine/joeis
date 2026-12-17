package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295491 Numbers that have exactly eight representations as a sum of six nonnegative squares.
 * @author Georg Fischer
 */
public class A295491 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295491() {
    super(6, 8);
  }
}
