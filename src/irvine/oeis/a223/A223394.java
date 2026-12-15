package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223394
 * @author Gregory Morse
 */
public class A223394 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223394() {
    super(GraphFactory.grid(4, 4), 0);
  }
}
