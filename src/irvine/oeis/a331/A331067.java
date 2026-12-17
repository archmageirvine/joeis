package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331067 Coordination sequence for tetravalent vertex in 1-skeleton of pentagonal icositetrahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331067 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331067() {
    super(4, Form.PENTAGONAL, Site.VERTEX);
  }
}
