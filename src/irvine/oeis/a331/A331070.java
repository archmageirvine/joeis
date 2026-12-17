package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331070 Coordination sequence for pentavalent vertex in 1-skeleton of pentagonal hexecontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331070 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331070() {
    super(5, Form.PENTAGONAL, Site.VERTEX);
  }
}
