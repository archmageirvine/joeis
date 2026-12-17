package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331059 Coordination sequence for first kind of tetravalent vertex in 1-skeleton of deltoidal icositetrahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331059 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331059() {
    super(4, Form.DELTOIDAL, Site.EDGE);
  }
}
