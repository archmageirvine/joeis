package irvine.oeis.a305;

import java.util.Arrays;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A305504 Heinz numbers of integer partitions whose distinct parts plus 1 are connected.
 * @author Gregory Morse
 */
public class A305504 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A305504() {
    super(true, p -> PartitionConnectivity.connected(Arrays.stream(p).map(k -> k + 1).toArray()));
  }
}
