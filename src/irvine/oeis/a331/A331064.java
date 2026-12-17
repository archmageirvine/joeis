package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331064 Coordination sequence for pentavalent vertex in 1-skeleton of rhombic triacontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331064 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331064() {
    super(5, Form.RHOMBIC, Site.VERTEX);
  }
}
