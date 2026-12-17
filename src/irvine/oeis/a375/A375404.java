package irvine.oeis.a375;

import irvine.oeis.PartitionPairConditions;

/**
 * A375404 Number of integer partitions of n whose minima of maximal anti-runs are not all different.
 * @author Gregory Morse
 */
public class A375404 extends PartitionPairConditions {

  /** Construct the sequence. */
  public A375404() {
    super(0, false, p -> repeatedEndpoint(p, false));
  }
}
