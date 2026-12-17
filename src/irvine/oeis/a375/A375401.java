package irvine.oeis.a375;

import irvine.oeis.PartitionPairConditions;

/**
 * A375401 Number of integer partitions of n whose maximal anti-runs do not all have different maxima.
 * @author Gregory Morse
 */
public class A375401 extends PartitionPairConditions {

  /** Construct the sequence. */
  public A375401() {
    super(0, false, p -> repeatedEndpoint(p, true));
  }
}
