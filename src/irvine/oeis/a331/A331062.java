package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331062 Coordination sequence for pentavalent vertex in 1-skeleton of deltoidal hexecontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331062 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331062() {
    super(5, Form.DELTOIDAL, Site.VERTEX);
  }
}
