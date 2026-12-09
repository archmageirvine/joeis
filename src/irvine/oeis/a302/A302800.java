package irvine.oeis.a302;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A302800 Irregular triangle read by rows: T(n,k) is the area of the k-th region of the diagram with n rows described in A237591.
 * described in A237591.
 * @author Gregory Morse
 */
public class A302800 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A302800() {
    super(Mode.COLUMN_GAP_SUM);
  }
}
