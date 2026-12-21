package irvine.oeis.a382;

import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A382241 Triangle read by rows: T(n,k) is the number of partitions of a 4-colored set of n objects into at most k parts with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A382241 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A382241() {
    super(new A382341());
  }
}
