package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223378
 * @author Gregory Morse
 */
public class A223378 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223378() {
    super(GraphFactory.grid(3, 3), 7);
  }
}
