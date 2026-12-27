package irvine.oeis.a119;

import irvine.oeis.triangle.DivisorRows;

/**
 * A119348 Triangle read by rows: row n contains, in increasing order, all the distinct sums of distinct divisors of n.
 * @author Gregory Morse
 */
public class A119348 extends DivisorRows {

  /** Construct the sequence. */
  public A119348() {
    super(1, 1, n -> subsetSums(divisors(n), true));
  }
}
