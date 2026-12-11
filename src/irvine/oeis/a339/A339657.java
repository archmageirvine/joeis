package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339657 Heinz numbers of non-loop-graphical partitions of even numbers.
 * @author Gregory Morse
 */
public class A339657 extends FilterSequence {

  /** Construct the sequence. */
  public A339657() {
    super(1, new A000027(), n -> GraphicalPartition.heinz(n, Kind.NON_LOOPS));
  }
}
