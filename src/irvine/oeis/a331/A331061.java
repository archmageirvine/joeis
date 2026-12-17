package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331061 Coordination sequence for tetravalent vertex in 1-skeleton of deltoidal hexecontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331061 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331061() {
    super(5, Form.DELTOIDAL, Site.EDGE);
  }
}
