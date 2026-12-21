package irvine.oeis.a319;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.SpanningPrimeIndices;

/**
 * A319496 Numbers whose prime indices are distinct and pairwise indivisible and whose own prime indices are connected and span an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A319496 extends SpanningPrimeIndices {

  /** Construct the sequence. */
  public A319496() {
    super(false, p -> distinct(p) && PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p), false);
  }
}
