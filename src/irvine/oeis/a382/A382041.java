package irvine.oeis.a382;

import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A382041 Triangle read by rows: T(n, k) is the number of partitions of n with at most k parts where 0 &lt;= k &lt;= n, and each part is one of four kinds.
 * @author Gregory Morse
 */
public class A382041 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A382041() {
    super(new A382344());
  }
}
