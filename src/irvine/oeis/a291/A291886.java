package irvine.oeis.a291;

import irvine.oeis.triangle.ColumnWeightedRowSumSequence;

/**
 * A291886 Total height of all symmetrically unique Dyck paths of semilength n.
 * @author Gregory Morse
 */
public class A291886 extends ColumnWeightedRowSumSequence {

  /** Construct the sequence. */
  public A291886() {
    super(0, new A291883());
  }
}
