package irvine.oeis.a329;

import irvine.oeis.PolyhedronCoordination;

/**
 * A329500 Coordination sequence for 1-skeleton of truncated icosahedron or "Buckyball".
 * @author Georg Fischer, Gregory Morse
 */
public class A329500 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A329500() {
    super(5, Form.TRUNCATED, Site.DART);
  }
}
