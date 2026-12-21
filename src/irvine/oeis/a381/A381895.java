package irvine.oeis.a381;

import irvine.oeis.a382.A382342;
import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A381895 Triangle read by rows: T(n, k) is the number of partitions of n with at most k parts where 0 &lt;= k &lt;= n, and each part is one of two kinds.
 * @author Gregory Morse
 */
public class A381895 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A381895() {
    super(new A382342());
  }
}
