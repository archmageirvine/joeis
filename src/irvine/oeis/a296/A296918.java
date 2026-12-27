package irvine.oeis.a296;

import irvine.math.graph.GraphFactory;

/**
 * A296918 List of coefficients of reduced chromatic polynomial of dodecahedron, highest order terms first.
 * @author Georg Fischer, Gregory Morse
 */
public class A296918 extends A296912 {

  /** Construct the sequence. */
  public A296918() {
    super(GraphFactory.petersen(10, 2), 3, true);
  }
}
