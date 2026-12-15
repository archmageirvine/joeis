package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223439
 * @author Gregory Morse
 */
public class A223439 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223439() {
    super(GraphFactory.petersen(8, 2), 7);
  }
}
