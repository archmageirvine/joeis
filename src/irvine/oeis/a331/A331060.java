package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331060 Coordination sequence for trivalent vertex in 1-skeleton of deltoidal hexecontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331060 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331060() {
    super(5, Form.DELTOIDAL, Site.FACE);
  }
}
