package irvine.oeis.a371;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371455 Numbers k such that if we take the binary indices of each prime index of k we get an antichain of sets.
 * @author Gregory Morse
 */
public class A371455 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A371455() {
    super(true, p -> PartitionConnectivity.antichain(p, true));
  }
}
