package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223379
 * @author Gregory Morse
 */
public class A223379 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223379() {
    super(GraphFactory.grid(3, 3), -1);
  }
}
