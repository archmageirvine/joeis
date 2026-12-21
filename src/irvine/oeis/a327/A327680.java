package irvine.oeis.a327;

import irvine.oeis.a309.A309973;
import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A327680 Total number of colors used in all colored integer partitions of n using all colors of an initial interval of the color palette such that parts i have distinct color patterns in arbitrary order and each pattern for a part i has i colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A327680 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A327680() {
    super(0, new A309973());
  }
}
