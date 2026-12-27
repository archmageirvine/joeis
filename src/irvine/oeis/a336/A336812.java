package irvine.oeis.a336;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A336812 Irregular triangle read by rows T(n,k), n &gt;= 1, k &gt;= 1, in which row n is constructed replacing every term of row n of A336811 with its divisors.
 * @author Gregory Morse
 */
public class A336812 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A336812() {
    super(1, 1, n -> partitionRankRow(n, false));
  }
}
