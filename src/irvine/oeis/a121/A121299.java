package irvine.oeis.a121;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A121299 Sum of the heights of all directed column-convex polyominoes of area n; here by the height of a polyomino one means the number of lines of slope -1 that pass through the centers of the polyomino cells.
 * @author Gregory Morse
 */
public class A121299 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A121299() {
    super(1, new A121298());
  }
}
