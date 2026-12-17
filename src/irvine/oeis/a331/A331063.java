package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331063 Coordination sequence for trivalent vertex in 1-skeleton of rhombic triacontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331063 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331063() {
    super(5, Form.RHOMBIC, Site.FACE);
  }
}
