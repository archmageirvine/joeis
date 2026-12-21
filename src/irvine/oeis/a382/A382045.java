package irvine.oeis.a382;

import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A382045 Triangle read by rows: T(n,k) is the number of partitions of a 3-colored set of n objects into at most k parts with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A382045 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A382045() {
    super(new A382340());
  }
}
