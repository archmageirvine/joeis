package irvine.oeis.a320;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.SpanningPrimeIndices;

/**
 * A320275 Numbers whose distinct prime indices are pairwise indivisible and whose own prime indices are connected and span an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A320275 extends SpanningPrimeIndices {

  /** Construct the sequence. */
  public A320275() {
    super(false, p -> PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p), false);
  }
}
