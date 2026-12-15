package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223371
 * @author Gregory Morse
 */
public class A223371 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223371() {
    super(GraphFactory.grid(3, 3), 0);
  }
}
