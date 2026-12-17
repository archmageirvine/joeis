package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331054 Coordination sequence for tetravalent vertex in 1-skeleton of disdyakis dodecahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331054 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331054() {
    super(4, Form.DISDYAKIS, Site.EDGE);
  }
}
