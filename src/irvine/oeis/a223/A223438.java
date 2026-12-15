package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223438
 * @author Gregory Morse
 */
public class A223438 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223438() {
    super(GraphFactory.petersen(8, 2), 6);
  }
}
