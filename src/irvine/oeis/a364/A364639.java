package irvine.oeis.a364;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A364639 Irregular triangle read by rows: T(n,k) = A237591(n,k) - A237591(n-1,k).
 * @author Gregory Morse
 */
public class A364639 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A364639() {
    super(Mode.GAP_INCREMENT);
  }
}
