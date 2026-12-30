package irvine.oeis.a322;

import irvine.math.graph.RegularHypergraphs;
import irvine.oeis.LambdaSequence;

/**
 * A322704 Number of regular hypergraphs on n labeled vertices with no singletons.
 * @author Gregory Morse
 */
public class A322704 extends LambdaSequence {

  /** Construct the sequence. */
  public A322704() {
    super(0, n -> new RegularHypergraphs(2, Math.toIntExact(n)).regular(Math.toIntExact(n)));
  }
}
