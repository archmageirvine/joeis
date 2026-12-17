package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331056 Coordination sequence for hexavalent vertex in 1-skeleton of disdyakis triacontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331056 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331056() {
    super(5, Form.DISDYAKIS, Site.FACE);
  }
}
