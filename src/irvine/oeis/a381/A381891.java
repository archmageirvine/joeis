package irvine.oeis.a381;

import irvine.oeis.a382.A382339;
import irvine.oeis.triangle.RowPartialSumTriangle;

/**
 * A381891 Triangle read by rows: T(n,k) is the number of partitions of a 2-colored set of n objects into at most k parts with 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A381891 extends RowPartialSumTriangle {

  /** Construct the sequence. */
  public A381891() {
    super(new A382339());
  }
}
