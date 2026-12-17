package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331068 Coordination sequence for first kind of trivalent vertex in 1-skeleton of pentagonal hexecontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331068 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331068() {
    super(5, Form.PENTAGONAL, Site.FACE);
  }
}
