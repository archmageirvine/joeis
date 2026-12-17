package irvine.oeis.a295;

import irvine.oeis.partition.SquarePartitionMultiplicity;

/**
 * A295155 Numbers that have exactly seven representations as a sum of five nonnegative squares.
 * @author Georg Fischer
 */
public class A295155 extends SquarePartitionMultiplicity {

  /** Construct the sequence. */
  public A295155() {
    super(5, 7);
  }
}
