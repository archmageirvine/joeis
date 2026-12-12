package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339658 Heinz numbers of loop-graphical partitions (of even numbers).
 * @author Gregory Morse
 */
public class A339658 extends FilterSequence {

  /** Construct the sequence. */
  public A339658() {
    super(1, new A000027(), n -> GraphicalPartition.heinz(n, Kind.LOOPS));
  }
}
