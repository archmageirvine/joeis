package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295492 Numbers that have exactly nine representations as a sum of six nonnegative squares.
 * @author Georg Fischer
 */
public class A295492 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295492() {
    super(6, 9);
  }
}
