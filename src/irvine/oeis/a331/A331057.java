package irvine.oeis.a331;

import irvine.oeis.PolyhedronCoordination;

/**
 * A331057 Coordination sequence for 10-valent vertex in 1-skeleton of disdyakis triacontahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A331057 extends PolyhedronCoordination {

  /** Construct the sequence. */
  public A331057() {
    super(5, Form.DISDYAKIS, Site.VERTEX);
  }
}
