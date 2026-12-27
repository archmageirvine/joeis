package irvine.oeis.a340;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A340035 Irregular triangle read by rows T(n,k) in which row n lists n blocks, where the m-th block consists of A000041(n-m) copies of the divisors of m, with 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A340035 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A340035() {
    super(1, 1, n -> partitionBlocks(n, false, false));
  }
}
