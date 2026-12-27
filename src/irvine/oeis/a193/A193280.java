package irvine.oeis.a193;

import irvine.oeis.triangle.DivisorRows;

/**
 * A193280 Triangle read by rows: row n contains, in increasing order, all the distinct sums of distinct proper divisors of n.
 * @author Gregory Morse
 */
public class A193280 extends DivisorRows {

  /** Construct the sequence. */
  public A193280() {
    super(1, 1, n -> subsetSums(divisors(n), false));
  }
}
