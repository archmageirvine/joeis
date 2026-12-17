package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331065 Coordination sequence for first kind of trivalent vertex in 1-skeleton of pentagonal icositetrahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331065 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331065() {
    super(4, Form.PENTAGONAL, Site.FACE);
  }
}
