package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295493 Numbers that have exactly ten representations as a sum of six nonnegative squares.
 * @author Georg Fischer
 */
public class A295493 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295493() {
    super(6, 10);
  }
}
