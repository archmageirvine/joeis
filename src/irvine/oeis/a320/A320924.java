package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A320924 Heinz numbers of multigraphical partitions.
 * @author Gregory Morse
 */
public class A320924 extends FilterSequence {

  /** Construct the sequence. */
  public A320924() {
    super(1, new A000027(), n -> GraphicalPartition.heinz(n, Kind.MULTI));
  }
}
