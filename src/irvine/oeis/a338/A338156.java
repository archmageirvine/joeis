package irvine.oeis.a338;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A338156 Irregular triangle read by rows in which row n lists n blocks, where the m-th block consists of A000041(m-1) copies of the divisors of (n - m + 1), with 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A338156 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A338156() {
    super(1, 1, n -> partitionBlocks(n, true, false));
  }
}
