package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223402
 * @author Gregory Morse
 */
public class A223402 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223402() {
    super(GraphFactory.grid(4, 4), -1);
  }
}
