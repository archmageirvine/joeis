package irvine.oeis.a121;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A121694 Sum of the vertical heights (i.e., number of rows) of all deco polyominoes of height n.
 * @author Gregory Morse
 */
public class A121694 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A121694() {
    super(1, new A121692());
  }
}
