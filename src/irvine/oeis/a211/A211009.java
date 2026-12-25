package irvine.oeis.a211;

import irvine.oeis.triangle.ModularPartitionRegions;

/**
 * A211009 Triangle read by rows: T(n,k) = number of cells in the k-column of the n-th region of j in the list of colexicographically ordered partitions of j, if 1&lt;=n&lt;=A000041(j), 1&lt;=k&lt;=A141285(n).
 * @author Gregory Morse
 */
public class A211009 extends ModularPartitionRegions {

  /** Construct the sequence. */
  public A211009() {
    super(Statistic.HEIGHTS);
  }
}
