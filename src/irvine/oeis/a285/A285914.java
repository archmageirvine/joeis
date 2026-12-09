package irvine.oeis.a285;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A285914 Irregular triangle read by rows: T(n,k), n&gt;=1, k&gt;=1, in which column k lists k's interleaved with k-1 zeros, and the first element of column k is in row k(k+1)/2.
 * k-1 zeros, and the first element of column k is in row k(k+1)/2.
 * @author Gregory Morse
 */
public class A285914 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A285914() {
    super(Mode.PARTS);
  }
}
