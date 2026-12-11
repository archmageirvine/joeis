package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A320922 Heinz numbers of graphical partitions.
 * @author Gregory Morse
 */
public class A320922 extends FilterSequence {

  /** Construct the sequence. */
  public A320922() {
    super(1, new A000027(), n -> GraphicalPartition.heinz(n, Kind.SIMPLE));
  }
}
