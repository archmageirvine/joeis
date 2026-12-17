package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295745 Numbers that have exactly five representations of a sum of seven nonnegative squares.
 * @author Georg Fischer
 */
public class A295745 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295745() {
    super(7, 5);
  }
}
