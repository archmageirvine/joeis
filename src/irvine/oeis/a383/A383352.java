package irvine.oeis.a383;

import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A383352 Triangle read by rows: T(n, k) is the number of partitions of a 2-colored set of n objects into at most k parts where 0 &lt;= k &lt;= n, and each part is one of 2 kinds.
 * @author Gregory Morse
 */
public class A383352 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A383352() {
    super(new A383351());
  }
}
