package irvine.oeis.a319;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.SpanningPrimeIndices;

/**
 * A319837 Numbers whose distinct prime indices are pairwise indivisible and whose own prime indices span an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A319837 extends SpanningPrimeIndices {

  /** Construct the sequence. */
  public A319837() {
    super(true, p -> PartitionConnectivity.antichain(p, false), false);
  }
}
