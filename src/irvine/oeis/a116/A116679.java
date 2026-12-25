package irvine.oeis.a116;

import irvine.oeis.triangle.DistinctParityArray;

/**
 * A116679 Triangle read by rows: T(n,k) is the number of partitions of n into distinct part and having exactly k even parts (n &gt;= 0, k &gt;= 0).
 * @author Gregory Morse
 */
public class A116679 extends DistinctParityArray {

  /** Construct the sequence. */
  public A116679() {
    super(Statistic.EVEN_COUNT);
  }
}
