package irvine.oeis.a340;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A340057 Irregular triangle read by rows T(n,k) in which row n lists n blocks, where the block m consists of the divisors of m multiplied by A000041(n-m), with 1 &lt;= m &lt;= n.
 * @author Gregory Morse
 */
public class A340057 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A340057() {
    super(1, 1, n -> partitionBlocks(n, false, true));
  }
}
