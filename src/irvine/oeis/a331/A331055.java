package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331055 Coordination sequence for tetravalent vertex in 1-skeleton of disdyakis triacontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331055 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331055() {
    super(5, Form.DISDYAKIS, Site.EDGE);
  }
}
