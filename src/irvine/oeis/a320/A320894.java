package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A320894 Numbers with an even number of prime factors (counted with multiplicity) that cannot be factored into distinct squarefree semiprimes.
 * @author Gregory Morse
 */
public class A320894 extends FilterSequence {

  /** Construct the sequence. */
  public A320894() {
    super(1, new A000027(), n -> GraphicalPartition.signature(n, Kind.NON_SIMPLE));
  }
}
