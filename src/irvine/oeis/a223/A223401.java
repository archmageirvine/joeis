package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223401
 * @author Gregory Morse
 */
public class A223401 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223401() {
    super(GraphFactory.grid(4, 4), 7);
  }
}
