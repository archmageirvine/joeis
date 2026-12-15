package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223440
 * @author Gregory Morse
 */
public class A223440 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223440() {
    super(GraphFactory.petersen(8, 2), -1);
  }
}
