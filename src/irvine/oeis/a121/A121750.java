package irvine.oeis.a121;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A121750 Number of columns of even length in all deco polyominoes of height n. A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121750 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A121750() {
    super(1, new A121748());
  }
}
