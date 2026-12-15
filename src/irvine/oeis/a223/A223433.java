package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223433
 * @author Gregory Morse
 */
public class A223433 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223433() {
    super(GraphFactory.petersen(8, 2), 0);
  }
}
