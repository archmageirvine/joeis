package irvine.oeis.a365;

import irvine.math.lattice.PolyominoCode;
import irvine.oeis.a246.A246521;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A365963 Let I(n) be the moment of inertia of the polyomino with binary code A246521(n+1) about an axis through its center of mass perpendicular to the plane of the polyomino, the polyomino having a unit point mass in the center of each of its cells. a(n) is I(n) times the number of cells of the polyomino.
 * its center of mass perpendicular to the plane of the polyomino, the polyomino having a unit point mass in the
 * center of each of its cells. a(n) is I(n) times the number of cells of the polyomino.
 * @author Gregory Morse
 */
public class A365963 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A365963() {
    super(1, new A246521().skip(1), k -> PolyominoCode.inertia(PolyominoCode.decode(k)));
  }
}
