package irvine.oeis.a318;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.SpanningPrimeIndices;

/**
 * A318401 Numbers whose prime indices are distinct and pairwise indivisible and whose own prime indices span an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A318401 extends SpanningPrimeIndices {

  /** Construct the sequence. */
  public A318401() {
    super(true, p -> distinct(p) && PartitionConnectivity.antichain(p, false), false);
  }
}
