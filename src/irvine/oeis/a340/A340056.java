package irvine.oeis.a340;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A340056 Irregular triangle read by rows T(n,k) in which row n lists n blocks, where the m-th block consists of the divisors of j multiplied by A000041(m-1), where j = n - m + 1 and 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A340056 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A340056() {
    super(1, 1, n -> partitionBlocks(n, true, true));
  }
}
