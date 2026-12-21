package irvine.oeis.a129;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A129162 Sum of heights of all skew Dyck paths of semilength n.
 * @author Gregory Morse
 */
public class A129162 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A129162() {
    super(1, new A129161());
  }
}
