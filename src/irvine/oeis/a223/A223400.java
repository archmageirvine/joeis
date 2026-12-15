package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223400
 * @author Gregory Morse
 */
public class A223400 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223400() {
    super(GraphFactory.grid(4, 4), 6);
  }
}
