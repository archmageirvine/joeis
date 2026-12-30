package irvine.oeis.a132;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A132891 Sum of the heights of all left factors of Dyck paths of length n.
 * @author Gregory Morse
 */
public class A132891 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A132891() {
    super(1, new A132890());
  }
}
