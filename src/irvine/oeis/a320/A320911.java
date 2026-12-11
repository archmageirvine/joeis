package irvine.oeis.a320;

import irvine.math.graph.GraphicalPartition;
import irvine.math.graph.GraphicalPartition.Kind;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A320911 Numbers with an even number of prime factors (counted with multiplicity) that can be factored into squarefree semiprimes.
 * @author Gregory Morse
 */
public class A320911 extends FilterSequence {

  /** Construct the sequence. */
  public A320911() {
    super(1, new A000027(), n -> GraphicalPartition.signature(n, Kind.MULTI));
  }
}
