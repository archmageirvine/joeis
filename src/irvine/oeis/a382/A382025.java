package irvine.oeis.a382;

import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A382025 Triangle read by rows: T(n, k) is the number of partitions of n with at most k parts where 0 &lt;= k &lt;= n, and each part is one of three kinds.
 * @author Gregory Morse
 */
public class A382025 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A382025() {
    super(new A382343());
  }
}
