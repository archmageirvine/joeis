package irvine.oeis.a329;

import irvine.oeis.PolyhedronCoordination;

/**
 * A329770 Coordination sequence for trivalent vertex in 1-skeleton of triakis icosahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A329770 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A329770() {
    super(5, Form.TRIAKIS, Site.FACE);
  }
}
