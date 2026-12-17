package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331058 Coordination sequence for trivalent vertex in 1-skeleton of deltoidal icositetrahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331058 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331058() {
    super(4, Form.DELTOIDAL, Site.FACE);
  }
}
