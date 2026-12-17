package irvine.oeis.a329;

import irvine.oeis.PolyhedronCoordination;

/**
 * A329772 Coordination sequence for 10-valent vertex in 1-skeleton of triakis icosahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A329772 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A329772() {
    super(5, Form.TRIAKIS, Site.VERTEX);
  }
}
