package irvine.oeis.a264;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A264116 Irregular triangle read by rows: T(n,k), n&gt;=1, k&gt;=1, of the alternating sum of entries 1 through k in the n-th row of A235791; the first element of column k is in row k(k+1)/2.
 * in the n-th row of A235791; the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A264116 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A264116() {
    super(Mode.ALT_COUNT);
  }
}
