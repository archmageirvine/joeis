package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A320923 Heinz numbers of connected graphical partitions.
 * @author Gregory Morse
 */
public class A320923 extends FilterSequence {

  /** Construct the sequence. */
  public A320923() {
    super(1, new A000027().skip(), n -> GraphicalPartition.heinz(n, Kind.CONNECTED_SIMPLE));
  }
}
