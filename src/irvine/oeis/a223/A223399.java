package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223399
 * @author Gregory Morse
 */
public class A223399 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223399() {
    super(GraphFactory.grid(4, 4), 5);
  }
}
