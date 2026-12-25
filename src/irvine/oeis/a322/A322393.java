package irvine.oeis.a322;

import irvine.math.partition.PartitionHypergraphCuts;
import irvine.oeis.a001.A001477;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A322393 Regular triangle read by rows where T(n,k) is the number of integer partitions of n with edge-connectivity k, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A322393 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A322393() {
    super(0, new A001477(), n -> PartitionHypergraphCuts.distribution(n.intValueExact(), false, false));
  }
}
