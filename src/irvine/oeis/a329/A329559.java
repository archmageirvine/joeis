package irvine.oeis.a329;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A329559 MM-numbers of multiset clutters (connected weak antichains of multisets).
 * @author Gregory Morse
 */
public class A329559 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A329559() {
    super(true, p -> PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p));
  }
}
