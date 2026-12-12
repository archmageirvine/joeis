package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A320925 Heinz numbers of connected multigraphical partitions.
 * @author Gregory Morse
 */
public class A320925 extends FilterSequence {

  /** Construct the sequence. */
  public A320925() {
    super(1, new A000027().skip(), n -> GraphicalPartition.heinz(n, Kind.CONNECTED_MULTI));
  }
}
