package irvine.oeis.a339;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339561 Products of distinct squarefree semiprimes.
 * @author Gregory Morse
 */
public class A339561 extends FilterSequence {

  /** Construct the sequence. */
  public A339561() {
    super(1, new A000027(), n -> GraphicalPartition.signature(n, Kind.SIMPLE));
  }
}
