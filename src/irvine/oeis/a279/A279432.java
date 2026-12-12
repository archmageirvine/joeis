package irvine.oeis.a279;

import irvine.math.lattice.GridTriangleBoxes;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A279432 Triangle read by rows: T(n,k), n&gt;=k&gt;=1, is the number of triangles with integer coordinates that have a bounding box of size n X k.
 * @author Gregory Morse
 */
public class A279432 extends LambdaTriangle {

  /** Construct the sequence. */
  public A279432() {
    super(1, 1, 1, GridTriangleBoxes::triangles);
  }
}
